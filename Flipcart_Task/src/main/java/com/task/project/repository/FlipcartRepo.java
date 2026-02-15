package com.task.project.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.task.project.entity.FlipcartEntity;

@Repository
public class FlipcartRepo {

	private List<FlipcartEntity> itemList = new ArrayList<>();
	private Long idCounter = 1L;

	public List<FlipcartEntity> findAll() {
		return itemList;
	}

	public FlipcartEntity save(FlipcartEntity item) {
		item.setItem_id(idCounter++);
		itemList.add(item);
		return item;
	}

	public Optional<FlipcartEntity> findById(Long id) {
		return itemList.stream().filter(item -> item.getItem_id().equals(id)).findFirst();
	}
}
