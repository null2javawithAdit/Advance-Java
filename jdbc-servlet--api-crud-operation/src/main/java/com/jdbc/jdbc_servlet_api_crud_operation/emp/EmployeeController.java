package com.jdbc.jdbc_servlet_api_crud_operation.emp;

import java.sql.Date;
import java.time.LocalDate;
import java.util.Scanner;

public class EmployeeController {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("=================================================");
		System.out.println("                 Tech Company".toUpperCase());
		System.out.println("=================================================");
		while(true) {
		System.out.println("          Employee Managment System".toUpperCase());
		System.out.println("-------------------------------------------------\n\n");
		
		System.out.println("1. Register New Employee");
		System.out.println("2. View All Employees");
		System.out.println("3. Search Employee by ID");
		System.out.println("4. Update Employee Details");
		System.out.println("5. Delete Employee Record");
		System.out.println("6. Exit Application");
		
		System.out.print("ENTER : ");
		int val = sc.nextInt();
		if(val == 1) {
			
			System.out.print("SurName : ");
			String sname = sc.next();
			System.out.print("Name : ");
			String name = sc.next();
			System.out.print("Email : ");
			String email = sc.next();
			if(!email.endsWith("@gmail.com"))
				throw new IllegalArgumentException("Please use Gmail");
			System.out.print("Year of Birth : ");
			int year = sc.nextInt();
			
			if(year > 2008)
				throw new IllegalArgumentException("Your Age is Less than 18!!!");
			else if(year < 1964)
				throw new IllegalArgumentException("Your Age is More than 60!!!");
			
			System.out.print("Month of Birth : ");
			int mon = sc.nextInt();
			System.out.print("Date of Birth : ");
			int date = sc.nextInt();
			
			Date dob = Date.valueOf(""+year+"-"+mon+"-"+date+"");
			LocalDate dn = LocalDate.now();
			Date doj = Date.valueOf(""+dn.getYear()+"-"+dn.getMonthValue()+"-"+dn.getDayOfMonth()+"");
			
			System.out.print("Experience(in years) : ");
			int exp = sc.nextInt();
			System.out.print("Job : ");
			String job = sc.next();
			System.out.print("Salary : ");
			double sal = sc.nextDouble();
			
			if(sal < 1000)
				throw new IllegalArgumentException("Salary is Very Less, Left that Job!!!");
			else if(sal > 100000000)
				throw new IllegalArgumentException("Salary is very High, Tell your Company Name!!!");
			
			EmpCRUDoperation.registration(name+" "+sname, email, dob, doj, exp, job, sal);
			
		}else if(val == 2) {
			EmpCRUDoperation.printAllEmployees();
		}else if(val == 3) {
			System.out.print("ID :"); int id = sc.nextInt();
			EmpCRUDoperation.searchEmpByID(id);
		}else if(val == 4) {
			
			System.out.print("Enter ID for updation : "); int uid = sc.nextInt();

			System.out.println("- - - - - - - - - -  Update - - - - - - - - - - -");
			
			System.out.println("1. Name");
			System.out.println("2. Email");
			System.out.println("3. DOB");
			System.out.println("4. Experience");
			System.out.println("5. Designation");
			System.out.println("6. Salary");
			System.out.print("Enter : ");
			int press = sc.nextInt();
			
			if(press == 1) {
				System.out.print("SurName : "); String sname = sc.next(); 
				System.out.print("Name : ");String name = sc.next();
				EmpCRUDoperation.updateEnameByID(uid, name+sname);
			}else if(press == 2) {
				System.out.print("Email : "); String email = sc.next();
				if(!email.endsWith("@gmail.com"))
					throw new IllegalArgumentException("Please use Gmail");
				EmpCRUDoperation.updateEmailByID(uid, email);
			}else if(press == 3) {
				System.out.print("Year of Birth : ");
				int year = sc.nextInt();
				
				if(year > 2008)
					throw new IllegalArgumentException("Your Age is Less than 18!!!");
				else if(year < 1964)
					throw new IllegalArgumentException("Your Age is More than 60!!!");
				
				
				System.out.print("Month of Birth : ");
				int mon = sc.nextInt();
				System.out.print("Date of Birth : ");
				int date = sc.nextInt();
				
				Date dob = Date.valueOf(""+year+"-"+mon+"-"+date+"");
				EmpCRUDoperation.updateDOBByID(uid, dob);
			}else if(press == 4) {
				System.out.print("Experience(in years) : "); int exp = sc.nextInt();
				EmpCRUDoperation.updateExperienceByID(uid, exp);
			}else if(press == 5) {
				System.out.print("Designation : "); String job = sc.next();
				EmpCRUDoperation.updateDesignationByID(uid, job);
			}else if(press == 6) {
				System.out.print("Salary : "); double sal = sc.nextDouble();
				if(sal < 1000)
					throw new IllegalArgumentException("Salary is Very Less, Left that Job!!!");
				else if(sal > 100000000)
					throw new IllegalArgumentException("Salary is very High, Tell your Company Name!!!");
				
				EmpCRUDoperation.updateSalaryByID(uid, sal);
			}
			
		}else if(val == 5){
			
			System.out.print("Employee ID : ");
			int id = sc.nextInt();
			EmpCRUDoperation.empdeletionbyID(id);
			
		}else if(val == 6) {
			System.out.println("\nExiting Employee Management System... \nThank you for your time. Have a productive day!");
			break;
		}
		
		}
		
	}

}
