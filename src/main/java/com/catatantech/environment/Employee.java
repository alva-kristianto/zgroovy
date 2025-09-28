/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.catatantech.environment;

import org.graalvm.polyglot.HostAccess;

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

	@HostAccess.Export
	public String getName() {
		return name;
	}

	@HostAccess.Export
	public void setName(String name) {
		this.name = name;
	}

	@HostAccess.Export
	public int getBasicSalary() {
		return basicSalary;
	}

	@HostAccess.Export
	public void setBasicSalary(int basicSalary) {
		this.basicSalary = basicSalary;
	}

	@HostAccess.Export
	public int getTransportAllowance() {
		return transportAllowance;
	}

	@HostAccess.Export
	public void setTransportAllowance(int transportAllowance) {
		this.transportAllowance = transportAllowance;
	}

	@HostAccess.Export
	public int getMealAllowance() {
		return mealAllowance;
	}

	@HostAccess.Export
	public void setMealAllowance(int mealAllowance) {
		this.mealAllowance = mealAllowance;
	}

	@HostAccess.Export
	public int getTakeHomePay() {
		return takeHomePay;
	}

	@HostAccess.Export
	public void setTakeHomePay(int takeHomePay) {
		this.takeHomePay = takeHomePay;
	}
	
}
