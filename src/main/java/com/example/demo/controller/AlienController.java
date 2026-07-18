package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import com.example.demo.dao.AlienRepo;
import com.example.demo.model.Alien;

@RestController
public class AlienController {
	
	@Autowired
	AlienRepo repo;
	
	@RequestMapping("/")
	public String home() {
		System.out.println("controller working");
		return "home.jsp";
	}
	
//	@RequestMapping("/addAlien")
//	public String addAlien(Alien alien) {
//		repo.save(alien);
//		return "home.jsp";
//	}
	
//	@RequestMapping("/getAlien")
//	public ModelAndView getAlien(@RequestParam int aid) {
//		ModelAndView mv=new ModelAndView("showAlien.jsp");
//		Alien alien = repo.findById(aid).orElse(new Alien());
//		System.out.println(repo.findByTech("java"));
//		System.out.println(repo.findByAidGreaterThan(102));
//		System.out.println(repo.findByAidLessThan(103));
//		System.out.println(repo.findByTechSorted("java"));
//		mv.addObject(alien);
//		return mv;
//	}
//	
//	Rest API
//	@RequestMapping("/aliens")
//	@ResponseBody
//	public String getAliens() {
//		return repo.findAll().toString();
//	}
//	
//	@RequestMapping("/alien/{aid}")
//	@ResponseBody
//	public String getAlien(@PathVariable("aid") int aid) {
//		
//		return repo.findById(aid).toString();
//	}
    
	//json format 
	
//	@RequestMapping(path="/aliens",produces= {"application/xml"}) data form in xml only
	@GetMapping("/aliens")
	//@ResponseBody
	public  List<Alien> getAliens() {
		return repo.findAll();
	}
	
	@RequestMapping("/alien/{aid}")
	@ResponseBody
	public  Optional<Alien> getAlien(@PathVariable("aid") int aid) {
		
		return repo.findById(aid);
	}
	//@PostMapping(path="/aliens",consumes= {"application/json"})
	@PostMapping("/alien")
	public Alien addAlien(@RequestBody Alien alien) {
		repo.save(alien);
		return alien;
		}
	
	@DeleteMapping("/alien/{aid}")
	public String deleteAlien(@PathVariable int aid) {
	    repo.deleteById(aid);
	    return "deleted";
	}
	//@PutMapping(path="/aliens",consumes= {"application/json"})
	@PutMapping("/alien")
	public Alien saveOrUpdateAlien(@RequestBody Alien alien) {
		repo.save(alien);
		return alien;
		}

    
}
