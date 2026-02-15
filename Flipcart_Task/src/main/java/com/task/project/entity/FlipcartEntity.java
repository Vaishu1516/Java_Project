package com.task.project.entity;

public class FlipcartEntity {

	private Long item_id;

	private String item_Name;

	private double price;

	private String category;

	private String description;

	public Long getItem_id() {
		return item_id;
	}

	public void setItem_id(Long item_id) {
		this.item_id = item_id;
	}

	public String getItem_Name() {
		return item_Name;
	}

	public void setItem_Name(String item_Name) {
		this.item_Name = item_Name;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public String getCategory() {
		return category;
	}

	public FlipcartEntity() {
		super();
	}

	public FlipcartEntity(Long item_id, String item_Name, double price, String category, String description) {
		super();
		this.item_id = item_id;
		this.item_Name = item_Name;
		this.price = price;
		this.category = category;
		this.description = description;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

}
