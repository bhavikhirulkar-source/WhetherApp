package com.example.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.Whether;

public interface WhetherRepo extends JpaRepository<Whether, Integer> {

	
	
}
