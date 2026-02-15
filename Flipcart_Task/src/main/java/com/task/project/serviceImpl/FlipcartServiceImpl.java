package com.task.project.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.task.project.entity.FlipcartEntity;
import com.task.project.repository.FlipcartRepo;

@Service
public class FlipcartServiceImpl {

	@Autowired
	public FlipcartRepo items_repo;
	
	public List<FlipcartEntity> getAll()
	{
		return items_repo.findAll();
	}

	public FlipcartEntity createItems(FlipcartEntity item) {
		return items_repo.save(item);
	}

	public Optional<FlipcartEntity> getById(Long id) {
		return items_repo.findById(id);

	}
}
