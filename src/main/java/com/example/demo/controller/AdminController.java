package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Admin;
import com.example.demo.service.AdmService;

@RestController
public class AdminController {
	
	@Autowired
	public AdmService aser;
	
	@PostMapping("/addadm")
	public Admin regAdmin(@RequestBody Admin adm)
	{
		return aser.addAdmin(adm);
		
	}
	@GetMapping ("/getadm")
	public List<Admin> getAdm()
	{
		return aser.getAdmin();
	}
	@DeleteMapping("/deleteadm/{id}")
	public void deleteAdmin(@PathVariable Integer id)
	{
		aser.deleteAdmin(id);
	}
	@PostMapping("/updateadm")
	public Admin updateAdmin(@RequestBody Admin adm)
	{
		return aser.updateAdmin(adm);
	}
}

