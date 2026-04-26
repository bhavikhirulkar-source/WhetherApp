package com.example.demo.Controler;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.Whether;
import com.example.demo.Service.WhetherService;

@RestController
public class WhetherController {
	@Autowired
	WhetherService s;

	@PostMapping("whether")
	String SaveWhetherdetails(@RequestBody Whether w) {

		s.SaveWhetherdetails(w);

		return "Whether added";

	}

	@GetMapping("Whether/{id}")
	Whether getWhetherdetails(@PathVariable int id) {

		return s.getWhetherdetails(id);

	}

}
