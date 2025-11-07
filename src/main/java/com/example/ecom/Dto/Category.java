package com.example.ecom.Dto;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Category {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String name;
	private String imgageName;
	private String isActive;
	public Category() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Category(int id, String name, String imgageName, String isActive) {
		super();
		this.id = id;
		this.name = name;
		this.imgageName = imgageName;
		this.isActive = isActive;
	}
	/**
	 * @return the id
	 */
	public int getId() {
		return id;
	}
	/**
	 * @param id the id to set
	 */
	public void setId(int id) {
		this.id = id;
	}
	/**
	 * @return the name
	 */
	public String getName() {
		return name;
	}
	/**
	 * @param name the name to set
	 */
	public void setName(String name) {
		this.name = name;
	}
	/**
	 * @return the imgageName
	 */
	public String getImgageName() {
		return imgageName;
	}
	/**
	 * @param imgageName the imgageName to set
	 */
	public void setImgageName(String imgageName) {
		this.imgageName = imgageName;
	}
	/**
	 * @return the isActive
	 */
	public String getIsActive() {
		return isActive;
	}
	/**
	 * @param isActive the isActive to set
	 */
	public void setIsActive(String isActive) {
		this.isActive = isActive;
	}
	
		
}
