/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.catatantech.zgraal;

import com.catatantech.environment.Employee;
import com.catatantech.environment.TheAlgo;
import com.catatantech.zgroovy.PayrollProcessor;
import com.catatantech.zgroovy.Zmode;
import org.graalvm.polyglot.Context;
import org.graalvm.polyglot.Value;

/**
 *
 * @author Admin
 */
public class DoGraal implements PayrollProcessor {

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
				executeGraal(employee, algo);
				break;
			default:
				throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
		}

		return "berhasil";
	}

	private String getScript() {
		
		return """
        zz.setTakeHomePay(zz.getBasicSalary() + zz.getMealAllowance() + zz.getTransportAllowance());
        """;
		
		
		/*
		return """
        employee.setTakeHomePay(345);
        """;
		*/
	}

	private void executeGraal(Employee employee, TheAlgo algo) {

		Context context = Context.create("js");

		// context.getBindings("js").putMember("employee", employee);
		Value jsBindings = context.getBindings("js");
		
		jsBindings.putMember("zz", employee);
		
		String script = getScript();

		context.eval("js", script);

		System.out.println("graal executed");
	}
}
