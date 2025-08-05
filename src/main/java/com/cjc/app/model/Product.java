package com.cjc.app.model;

public class Product {

private Integer id;
	
	private String name;
	
	private Double price;
	
	private String color;
	
	private String category;
	
	public Product() {
		// TODO Auto-generated constructor stub
	}

	public Product(Integer id, String name, Double price, String color, String category) {
		super();
		this.id = id;
		this.name = name;
		this.price = price;
		this.color = color;
		this.category = category;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	@Override
	public String toString() {
		return "Product [id=" + id + ", name=" + name + ", price=" + price + ", color=" + color + ", category="
				+ category + "]";
	}

}
