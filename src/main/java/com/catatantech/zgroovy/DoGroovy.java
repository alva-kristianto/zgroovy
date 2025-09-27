/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.catatantech.zgroovy;

import com.catatantech.environment.Employee;
import com.catatantech.environment.TheAlgo;

/**
 *
 * @author Admin
 */
public class DoGroovy implements PayrollProcessor {
	public void doWork() {
		System.out.println("do nothing");
	}

	@Override
	public String doProcess(Employee employee, TheAlgo algo) {
		// throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
		employee.setTakeHomePay(employee.getBasicSalary() + employee.getMealAllowance() + employee.getTransportAllowance());
		return "berhasil";
	}
}
