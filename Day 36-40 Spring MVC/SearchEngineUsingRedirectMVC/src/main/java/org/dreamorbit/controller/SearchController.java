package org.dreamorbit.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.view.RedirectView;

@Controller
public class SearchController {

	@RequestMapping(value = "/search", method = RequestMethod.POST)
	public RedirectView googleRedirect(@RequestParam("s1") String s1) {
		
		RedirectView rv = new RedirectView();
		rv.setUrl("https://www.google.com/search?q="+s1);
		
		return rv;
	}
}
