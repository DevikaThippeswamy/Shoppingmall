package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Admin;
import com.example.demo.repository.AdmRepository;

@Service
public class AdmService {
	
	@Autowired
	public AdmRepository arepo;
	
	public Admin addAdmin(Admin adm)
	{
		return arepo.save(adm);
	}
	public List<Admin> getAdmin()
	{
		return arepo.findAll();
	}
	public void deleteAdmin(int id)
	{
		arepo.deleteById(id);
	}
	
	public Admin updateAdmin(Admin adm)	
	{
		Integer admid=adm.getAdmid();
		Admin adm1=arepo.findById(admid).get();
		adm1.setAname(adm.getAname());
		return arepo.save(adm1);
	}
}
	
	
	

	
	
	