package com.task.project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.task.project.entity.FlipcartEntity;

import com.task.project.serviceImpl.FlipcartServiceImpl;

@RestController
@RequestMapping("/api/item")
public class FlipcartController {

	@Autowired
	public FlipcartServiceImpl service;
	
	@GetMapping
	public List<FlipcartEntity> getAllItems()
	{
		return service.getAll();
	}

	@PostMapping
	public FlipcartEntity createItems(@RequestBody FlipcartEntity item) {
		return service.createItems(item);
	}

	@GetMapping("/{id}")
	public FlipcartEntity getItemById(@PathVariable Long id) {
		return service.getById(id).orElseThrow(() -> new RuntimeException("Item not found " + id));
	}

}
