package org.mongol.lang.siqinbilige.controller;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.mongol.lang.siqinbilige.dao.MenuDao;
import org.mongol.lang.siqinbilige.utils.Utils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

	@Autowired
	private MenuDao menuDao;

	@RequestMapping("/")
    String index(){
        return "index";
    }

	@RequestMapping(value = "/login", method = RequestMethod.GET)
	public String login(
				@RequestParam(value = "error", required = false) String error,
				@RequestParam(value = "logout", required = false) String logout,
                Model model ) {

        String errorMessage = null;
        if(error != null) {
            errorMessage = "ᠬᠡᠷᠡᠭᠯᠡᠭᠴᠢ ᠪᠤᠶᠤ ᠨᠢᠭᠤᠴᠠ ᠦᠭᠡ ᠴᠢᠨᠢ ᠪᠤᠷᠤᠭᠤ ᠪᠠᠢᠨ᠎ᠠ᠃";
        }

        if(logout != null) {
            errorMessage = "You have been successfully logged out !!";
        }

        model.addAttribute("errorMessage", errorMessage);

        return "login";

	}

    @RequestMapping(value="/logout", method = RequestMethod.GET)
    public String logout( HttpServletRequest request, HttpServletResponse response ) {

    	Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null){    
            new SecurityContextLogoutHandler().logout(request, response, auth);
        }

        return "redirect:/login?logout=true";

    }

	@RequestMapping(value = "/menu", method = RequestMethod.GET)
	public String menu( Model model ) {

		model.addAttribute("list", menuDao.getActive(Utils.getLoginUserName()) );

		return "menu";

	}

}
