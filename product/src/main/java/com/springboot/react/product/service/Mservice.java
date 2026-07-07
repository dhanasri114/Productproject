package com.springboot.react.product.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springboot.react.product.details.Mobiles;
import com.springboot.react.product.repos.MobileRepository;

@Service
public class Mservice 
{
	@Autowired
	MobileRepository mrepo;
	
	public Mobiles addMobiles(Mobiles mobil)
	{
		return mrepo.save(mobil);
	}
	
	public List<Mobiles> addMobilesAll(List<Mobiles> mobile)
	{
		return mrepo.saveAll(mobile);
	}
	
	public Mobiles getById(int mid)
	{
		
		return mrepo.findById(mid).orElse(null);
	}
	
	public Mobiles getByBrand(String brand)
	{
		return mrepo.findByBrand(brand);
	}
	
	public Mobiles updateMobiles(int mid,String brand )
	{
		Mobiles mo=new Mobiles();
		mo=mrepo.findById(mid).orElse(null);
		mo.setBrand(brand);
		
		return mrepo.save(mo);
	}
	
	public Mobiles updateAll(int mid,Mobiles mob)
	{
		Mobiles mobil=new Mobiles();
		mobil=mrepo.findById(mid).orElse(null);
		
		mobil.setColor(mob.getColor());
		mobil.setBrand(mob.getBrand());
		mobil.setCost(mob.getCost());
		
		return mrepo.save(mobil);
		
	}
	
	public List<Mobiles> getMobilesAll()
	{
		return mrepo.findAll();
	}
}
