package com.manning.springstarthere1sted.laurentiuspilca.chapter7.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {
	@GetMapping("/")
	public String home() {
		return "home.html";
	}
}
