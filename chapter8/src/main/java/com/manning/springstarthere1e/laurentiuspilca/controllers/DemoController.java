package com.manning.springstarthere1e.laurentiuspilca.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class DemoController {
	@RequestMapping("/home0")
	public String home0(Model page) {
		page.addAttribute("username", "John Doe");
		page.addAttribute("color", "red");
		return "home0.html";
	}

	@RequestMapping("/home1")
	public String home1(@RequestParam String color, Model page) {
		page.addAttribute("username", "Jane Doe");
		page.addAttribute("color", color);
		return "home1.html";
	}

	@RequestMapping("/home2")
	public String home2(
		@RequestParam(required = false) String name, 
		@RequestParam(required = false) String color, 
		Model page
	) {
		page.addAttribute("username", name);
		page.addAttribute("color", color);
		return "home2.html";
	}

	@RequestMapping("/home3/{color}")
	public String home3(@PathVariable String color, Model page) {
		page.addAttribute("username", "Elliot Alderson");
		page.addAttribute("color", color);
		return "home3.html";
	}
}
