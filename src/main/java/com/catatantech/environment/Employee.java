/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.catatantech.environment;

/**
 *
 * @author Admin
 */
public class Employee {
	private String empId = "";
	private String name = "";
	private int basicSalary = 0;
	private int transportAllowance = 0;
	private int mealAllowance = 0;
	private int takeHomePay = 0;
	private Project project = null;
	private String algoRecommendation = "";
	
	

	public String getAlgoRecommendation() {
		return algoRecommendation;
	}

	public void setAlgoRecommendation(String algoRecommendation) {
		this.algoRecommendation = algoRecommendation;
	}
	
	public Project getProject() {
		return project;
	}

	public void setProject(Project project) {
		this.project = project;
	}
	
	public String getEmpId() {
		return empId;
	}

	public void setEmpId(String empId) {
		this.empId = empId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getBasicSalary() {
		return basicSalary;
	}

	public void setBasicSalary(int basicSalary) {
		this.basicSalary = basicSalary;
	}

	public int getTransportAllowance() {
		return transportAllowance;
	}

	public void setTransportAllowance(int transportAllowance) {
		this.transportAllowance = transportAllowance;
	}

	public int getMealAllowance() {
		return mealAllowance;
	}

	public void setMealAllowance(int mealAllowance) {
		this.mealAllowance = mealAllowance;
	}

	public int getTakeHomePay() {
		return takeHomePay;
	}

	public void setTakeHomePay(int takeHomePay) {
		this.takeHomePay = takeHomePay;
	}
	
}
