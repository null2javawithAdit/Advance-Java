package jdbc_servlet_prepared_crud_project.controller;

import jdbc_servlet_prepared_crud_project.dao.ProductDao;
import jdbc_servlet_prepared_crud_project.dto.ProductRequestDto;

public class DisplayProductByID {
	
	public static void main(String[] args) {
		
		ProductRequestDto dto = new ProductDao().displayProductbyID(101);
		
		// OR dto.displayProductbyID(101); to do this Data type should be of dao only.
		
		if(dto != null) {
			System.out.println(dto);
		}else {
			System.out.println("ID is wrong OR something went wrong");
		}
	}

}
