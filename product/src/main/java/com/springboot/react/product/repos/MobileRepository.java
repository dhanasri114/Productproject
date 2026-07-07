package com.springboot.react.product.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.springboot.react.product.details.Mobiles;

@Repository
public interface MobileRepository extends JpaRepository<Mobiles, Integer>
{
	Mobiles findByBrand(String brand);
}
