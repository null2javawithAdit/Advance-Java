package jdbc_servlet_prepared_crud_project.controller;

import java.time.LocalDate;

import jdbc_servlet_prepared_crud_project.dao.ProductDao;

public class UpdateProductExpdByID {
	
	public static void main(String[] args) {
		
		ProductDao dao = new ProductDao();
		
		boolean a = dao.updateExpdByID(101, LocalDate.parse("2024-01-01"));
		String msg = a?"Data Updated":"ID is wrong OR somthing went wrong";
		System.out.println(msg);
	}

}
