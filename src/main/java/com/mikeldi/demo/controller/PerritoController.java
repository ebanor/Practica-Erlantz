package com.mikeldi.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/practica")
public class PerritoController {
	
	@GetMapping("/perrito")
	public String perrito() {
		return"perrito";
	}
}
