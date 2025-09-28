package com.catatantech.zgroovy;

import com.catatantech.environment.Employee;
import com.catatantech.environment.Project;
import com.catatantech.environment.TheAlgo;
import com.catatantech.zgraal.DoGraal;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");
		
		App app = new App();
		app.doWork();
    }
	
	private void doWork() {
		Employee emp1 = new Employee();
		Employee emp2 = new Employee();
		TheAlgo algo = new TheAlgo();
		
		emp1.setName("satu");
		emp1.setBasicSalary(1000);
		emp1.setEmpId("E001");
		emp1.setMealAllowance(100);
		emp1.setTransportAllowance(500);
		Project proj1 = new Project();
		proj1.setName("pro1");
		proj1.setProjectId("proId1");
		emp1.setProject(proj1);
		
		emp2.setName("dua");
		emp2.setBasicSalary(2000);
		emp2.setEmpId("E002");
		emp2.setMealAllowance(200);
		emp2.setTransportAllowance(700);
		Project proj2 = new Project();
		proj2.setName("pro2");
		proj2.setProjectId("proId2");
		emp2.setProject(proj2);		
		
		PayrollProcessor groovy = new DoGroovy();
		PayrollProcessor graal = new DoGraal();
		
		// groovy.doProcess(emp1, algo, Zmode.NORMAL);
		// graal.doProcess(emp2, algo, Zmode.NORMAL);
		
		groovy.doProcess(emp1, algo, Zmode.SCRIPT);
		graal.doProcess(emp2, algo, Zmode.SCRIPT);
		
		System.out.println("emp1 thp : " + emp1.getTakeHomePay());
		System.out.println("emp2 thp : " + emp2.getTakeHomePay());
		
	}
}
