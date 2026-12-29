package jdbc_servlet_prepared_crud_project.controller;

import java.time.LocalDate;

import jdbc_servlet_prepared_crud_project.dto.ProductRequestDto;
import jdbc_servlet_prepared_crud_project.services.ProductServices;

public class ProductController {

	public static void main(String[] args) {

		ProductRequestDto dto = new ProductRequestDto();

		dto.setId(103);
		dto.setName("T-shirt");
		dto.setPrice(1500);
		dto.setMfd(LocalDate.parse("2026-01-10"));
		dto.setExpd(LocalDate.parse("2027-01-10"));

		ProductServices
		productService = new ProductServices();

		productService.registerProductServices(dto);
	}

}
