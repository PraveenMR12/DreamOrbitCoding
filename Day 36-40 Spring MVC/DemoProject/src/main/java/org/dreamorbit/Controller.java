package org.dreamorbit;

import org.apache.tomcat.util.log.UserDataHelper.Mode;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@org.springframework.stereotype.Controller
public class Controller {
	@RequestMapping(value="/add", method = RequestMethod.POST )
	public String addNumber(@RequestParam("t1") int t1, @RequestParam("t2") int t2 , Model model) {
		int result = t1+ t2;
		model.addAttribute("val", result);
		
		return "addNum";
	}

}
