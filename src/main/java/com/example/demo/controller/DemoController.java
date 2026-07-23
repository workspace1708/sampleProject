package com.example.demo.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/demo")
public class DemoController {
	private Logger log = LoggerFactory.getLogger(DemoController.class);

	@GetMapping("/getData")
	public String getData() {
		log.info("Hello");
		return "success";
	}
}
