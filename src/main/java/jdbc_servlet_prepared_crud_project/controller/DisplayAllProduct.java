package jdbc_servlet_prepared_crud_project.controller;

import java.util.List;

import jdbc_servlet_prepared_crud_project.dao.ProductDao;
import jdbc_servlet_prepared_crud_project.dto.ProductRequestDto;

public class DisplayAllProduct {
	
	public static void main(String[] args) {
		
		List<ProductRequestDto> dtos =new ProductDao().displayAllProduct();
		
		for (ProductRequestDto productRequestDto : dtos) {
			System.out.println(productRequestDto);
		}
	}

}
