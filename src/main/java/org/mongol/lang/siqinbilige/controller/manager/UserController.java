package org.mongol.lang.siqinbilige.controller.manager;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.mongol.lang.siqinbilige.dao.AuthorityDao;
import org.mongol.lang.siqinbilige.dao.UserDao;
import org.mongol.lang.siqinbilige.entity.Authority;
import org.mongol.lang.siqinbilige.entity.User;
import org.mongol.lang.siqinbilige.utils.Constants;
import org.mongol.lang.siqinbilige.utils.Utils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/manager/user")
public class UserController {

	public static String HTML_PATH = "/manager/user";

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
	private UserDao userDao;

	@Autowired
	private AuthorityDao authorityDao;

	@RequestMapping(value = "/list", method = RequestMethod.GET)
	String listGet(
			@RequestParam(value = "keyword", required = false) String keyword,
			Model model
			) {

		model.addAttribute("keyword", keyword);
		model.addAttribute("list", userDao.found(keyword, Constants.SELECT_LIMIT));

		return HTML_PATH + "/list";
	}

	@RequestMapping(value = "/list", method = RequestMethod.POST)
	String listPost(
			@RequestParam("keyword") String keyword,
			Model model) {

		model.addAttribute("keyword", keyword);
		model.addAttribute("list", userDao.found(keyword, Constants.SELECT_LIMIT));

		return HTML_PATH + "/list";
	}

	@RequestMapping(value = "/detail", method = RequestMethod.GET)
	public String detailGet(
			@RequestParam("id") long id,
			@RequestParam(value = "keyword", required = false) String keyword,
			Model model) {

		String [] roles = new String[]{};
		User entity = new User();
		if( userDao.exists(id) ) {
			entity = userDao.getById(id);
			roles = authorityDao.getByName(entity.getUsername());
		}

		List<String[]> authorities = new ArrayList<String[]>();
		for (Map.Entry<String, String> entry : Constants.AUTHORITY_MAP.entrySet()) {
			String checked = "false";
			for (int i = 0; i < roles.length; i++) {
				if( roles[i].equals(entry.getKey())) {
					checked = "true";
					break;
				}
			}
			authorities.add(new String[] {entry.getKey(),entry.getValue(),checked});
		}

		model.addAttribute("keyword", keyword);
		model.addAttribute("detail", entity);
		model.addAttribute("authorities", authorities);
		model.addAttribute("enableds", Constants.ENABLED_MAP);

		return HTML_PATH + "/detail";
	}

	@RequestMapping(value = "/detail", method = RequestMethod.POST)
	public String detailPost(
			@RequestParam("id") long id,
			@RequestParam("username") String username,
			@RequestParam("password") String password,
			@RequestParam("roles") String [] roles,
			@RequestParam("enabled") int enabled,
			@RequestParam("keyword") String keyword,
			Model model) {

		User entity = new User();
		entity.setId(id);
		User loginUser = userDao.getByName(Utils.getLoginUserName());
		if( loginUser != null  ) {
			entity.setUserId(loginUser.getId());
		}

		List<String[]> authorities = new ArrayList<String[]>();
		for (Map.Entry<String, String> entry : Constants.AUTHORITY_MAP.entrySet()) {
			String checked = "false";
			for (int i = 0; i < roles.length; i++) {
				if( roles[i].equals(entry.getKey())) {
					checked = "true";
					break;
				}
			}
			authorities.add(new String[] {entry.getKey(),entry.getValue(),checked});
		}

		entity.setUpdateDate(new Date());
		entity.setUsername(username);
		entity.setPassword(passwordEncoder.encode(password));
		entity.setEnabled(enabled);
		
		userDao.updateWithInsert(entity);
		authorityDao.deleteByName(entity.getUsername());
		for (int i = 0; i < roles.length; i++) {
			Authority auth = new Authority();
			auth.setUpdateDate(new Date());
			auth.setUsername(entity.getUsername());
			auth.setAuthority(roles[i]);
			authorityDao.updateWithInsert(auth);
		}

		model.addAttribute("keyword", keyword);
		model.addAttribute("detail", userDao.getById(entity.getId()));
		model.addAttribute("authorities", authorities);
		model.addAttribute("enableds", Constants.ENABLED_MAP);

		return HTML_PATH + "/detail";
	}

}
