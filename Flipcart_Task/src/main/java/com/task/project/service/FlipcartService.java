package com.task.project.service;


import java.util.List;
import java.util.Optional;


import com.task.project.entity.FlipcartEntity;

public interface FlipcartService {
	
	public List<FlipcartEntity> getAll();

	public FlipcartEntity createItems(FlipcartEntity item);
	
	public Optional<FlipcartEntity> getById(Long id);
}
