/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.catatantech.zgroovy;

import com.catatantech.environment.Employee;
import com.catatantech.environment.TheAlgo;
import static com.catatantech.zgroovy.Zmode.NORMAL;
import static com.catatantech.zgroovy.Zmode.SCRIPT;
import groovy.lang.Binding;
import groovy.lang.GroovyShell;

/**
 *
 * @author Admin
 */
public class DoGroovy implements PayrollProcessor {

	public void doWork() {
		System.out.println("do nothing");
	}

	@Override
	public String doProcess(Employee employee, TheAlgo algo, Zmode mode) {

		switch (mode) {
			case NORMAL:
				employee.setTakeHomePay(employee.getBasicSalary() + employee.getMealAllowance() + employee.getTransportAllowance());
				break;
			case SCRIPT:
				executeGroovy(employee, algo);
				break;
			default:
				throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
		}

		return "berhasil";
	}

	private String getScript() {
		return """
        employee.setTakeHomePay(employee.getBasicSalary() + employee.getMealAllowance() + employee.getTransportAllowance());
        """;
	}

	private void executeGroovy(Employee employee, TheAlgo algo) {

		Binding binding = new Binding();
		binding.setVariable("employee", employee);
		
		GroovyShell shell = new GroovyShell(binding);
		String script = getScript();
		shell.evaluate(script);

		System.out.println("groovy executed");
	}
	
	
}
