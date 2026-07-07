package com.springboot.react.product.details;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Mobiles 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int mid;
	private String color;
	private String brand;
	private int cost;
	
	public int getMid() {
		return mid;
	}
	public void setMid(int mid) {
		this.mid = mid;
	}
	public String getColor() {
		return color;
	}
	public void setColor(String color) {
		this.color = color;
	}
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	public int getCost() {
		return cost;
	}
	public void setCost(int cost) {
		this.cost = cost;
	}
	
	@Override
	public String toString() {
		return "Mobiles [mid=" + mid + ", color=" + color + ", brand=" + brand + ", cost=" + cost + "]";
	}
}
