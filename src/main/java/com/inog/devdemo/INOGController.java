package com.inog.devdemo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.websocket.server.PathParam;

@RestController
public class INOGController {

	@GetMapping("saysalam")
	public String saySalam() {
		return "Assalamwalaikum ";
	}

//	@GetMapping("saysalam2")
//	public String saySalam2(@RequestParam String name) {
//		return "Assalamwalaikum  " + name.toUpperCase();
//	}

	@GetMapping("saysalam2")
	public String saySalam2(@RequestParam("name") String name) {
		return "Assalamwalaikum  " + name.toUpperCase();
	}

	@GetMapping("saysalam3")
	public String saySalam3(@RequestParam("fName") String fName, @RequestParam("lName") String lName) {
		return "Assalamwalaikum  " + fName + " " + lName;
	}

	@GetMapping("saysalam4/{name}")
	public String saySalam4(@PathVariable("name") String name) {
		return "Assalamwalaikum  " + name;
	}

	@GetMapping("saysalam5/{fName}/{lName}")
	public String saySalam5(@PathVariable("fName") String fName, @PathVariable("lName") String lName) {
		return "Assalamwalaikum  " + fName + " " + lName;
	}

	@GetMapping("getstudent")
	public Student getStudent() {
		return new Student(1, "ali");
	}

	@GetMapping("getstudent2")
	public Student getStudent2(@RequestParam("stuId") Integer stuId, @RequestParam("stuName") String stuName) {
		return new Student(stuId, stuName);
	}

}