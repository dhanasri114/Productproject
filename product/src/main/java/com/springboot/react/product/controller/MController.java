package com.springboot.react.product.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.react.product.details.Mobiles;
import com.springboot.react.product.service.Mservice;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
public class MController 
{
	@Autowired
	Mservice servic;
	@PostMapping("mobiles")
	public Mobiles addMobilesAll(@RequestBody Mobiles mobil)
	{
		return servic.addMobiles(mobil);
	}
	
	@PostMapping("mobiles/all")
	public List<Mobiles> addAll(@RequestBody List<Mobiles> mobiles)
	{
		return servic.addMobilesAll(mobiles);
	}
	
	
	@PutMapping("/mobiles/update/brand/{mid}/brand")
	public Mobiles updateMobileByBrand(@PathVariable int mid,@RequestBody String brand)
	{
		return servic.updateMobiles(mid, brand);
	}
	
	@PutMapping("mobiles/update/{mid}")
	public Mobiles updateByAll(@PathVariable int mid,@RequestBody Mobiles mob)
	{
		return servic.updateAll(mid, mob);
	}
	
	@GetMapping("mobiles/get/all")
	public List<Mobiles> getMobilesAll()
	{
		return servic.getMobilesAll();
	}
	
	@GetMapping("mobiles/get/{mid}")
	public Mobiles getById(@PathVariable int mid)
	{
		return servic.getById(mid);
	}
	
	@GetMapping("mobiles/{brand}")
	public Mobiles getByBrand(@PathVariable String brand)
	{
		return servic.getByBrand(brand);
	}
}
