package org.mongol.lang.siqinbilige.config;

import org.apache.tomcat.jdbc.pool.DataSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.Ordered;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.builders.WebSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;

@Configuration
@EnableWebSecurity
@PropertySource("classpath:application.properties")
public class WebSecurityConfig extends WebSecurityConfigurerAdapter {

	@Autowired
    PasswordEncoder passwordEncoder;

	@Autowired
	private DataSource dataSource;

	public void configure(WebSecurity webSecurity) throws Exception {
	    webSecurity.ignoring().antMatchers("/user/**", "/service/**");
	}

	@Override
	protected void configure(HttpSecurity httpSecurity) throws Exception {
		httpSecurity
			.authorizeRequests().antMatchers("/", "/css/**", "/static/**", "/webjars/**", "/user/**", "/service/**").permitAll()
			.and()
			.authorizeRequests().antMatchers("/admin/**").hasRole("ADMINISTRATOR")
			.and()
			.authorizeRequests().antMatchers("/manager/**").hasRole("MANAGER")
			.and()
			.authorizeRequests().antMatchers("/editor/**").hasAnyRole("EDITOR","DEMO")
			.and()
//			.authorizeRequests().antMatchers("/editor/**").hasRole("DEMO")
//			.and()
//			.authorizeRequests().antMatchers("/service/**").hasRole("SERVICE")
//			.and()
//			.authorizeRequests().antMatchers("/user/**").hasRole("USER")
//			.and()
//			.authorizeRequests().anyRequest().authenticated()
//			.and()
				.formLogin()
				.loginPage("/login")
				.failureUrl("/login?error=true")
				.defaultSuccessUrl("/menu", true)
				.permitAll()
			.and()
				.logout()
				.logoutSuccessUrl("/login?logout=true")
				.invalidateHttpSession(true)
				.clearAuthentication(true)
				.logoutRequestMatcher(new AntPathRequestMatcher("/logout"))
				.permitAll()
			.and()
			    .httpBasic()
			.and()
				.csrf()
				.disable();

		httpSecurity.headers().frameOptions().disable();
	}

	@Autowired
	public void configureGlobal(AuthenticationManagerBuilder auth) throws Exception {

		auth.jdbcAuthentication()
			.dataSource(dataSource)
			.usersByUsernameQuery("select username, password, enabled from users where username=?")
			.authoritiesByUsernameQuery("select username, authority from authorities where username=?")
			.passwordEncoder(passwordEncoder);

//	    auth.inMemoryAuthentication().withUser("admin").password(passwordEncoder().encode("sqin6719")).roles("ADMIN");
//		auth.inMemoryAuthentication().withUser("user").password(passwordEncoder().encode("sqin6719")).roles("USER");

	}

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

    public void addViewControllers(ViewControllerRegistry registry) {
        registry.addViewController("/login").setViewName("login");
        registry.setOrder(Ordered.HIGHEST_PRECEDENCE);
    }
    
}
