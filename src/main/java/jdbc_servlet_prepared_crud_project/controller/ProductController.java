package jdbc_servlet_prepared_crud_project.controller;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import jdbc_servlet_prepared_crud_project.dao.ProductDao;
import jdbc_servlet_prepared_crud_project.dto.ProductRequestDto;
import jdbc_servlet_prepared_crud_project.services.ProductServices;

public class ProductController {

	public static void main(String[] args) {

		//ProductRequestDto dto = new ProductRequestDto();

//		dto.setId(103);
//		dto.setName("T-shirt");
//		dto.setPrice(1500);
//		dto.setMfd(LocalDate.parse("2026-01-10"));
//		dto.setExpd(LocalDate.parse("2027-01-10"));

//		ProductServices
//		productService = new ProductServices();

		//productService.registerProductServices(dto);
		
		ProductRequestDto p1 = new ProductRequestDto(102, "Laptop", 55000.00,
		        LocalDate.of(2024, 1, 15), LocalDate.of(2027, 1, 15));

		ProductRequestDto p2 = new ProductRequestDto(104, "Mobile", 25000.00,
		        LocalDate.of(2024, 3, 10), LocalDate.of(2026, 3, 10));

		ProductRequestDto p3 = new ProductRequestDto(105, "Keyboard", 1500.00,
		        LocalDate.of(2025, 2, 5), LocalDate.of(2028, 2, 5));

		ProductRequestDto p4 = new ProductRequestDto(106, "Mouse", 800.00,
		        LocalDate.of(2025, 5, 20), LocalDate.of(2028, 5, 20));

		ProductRequestDto p5 = new ProductRequestDto(107, "Monitor", 12000.00,
		        LocalDate.of(2024, 6, 12), LocalDate.of(2027, 6, 12));
		
		List<ProductRequestDto> dtos = new ArrayList<ProductRequestDto>(Arrays.asList(p1,p2,p3,p4,p5));
		
		int[] res = new ProductDao().createMultipleProduct(dtos);
		
		if(res != null) {
			
			System.out.println("Data Stored");
			System.out.println("Data sent "+dtos.size());
			System.out.println("Row effected "+res.length);
			
		}else
			System.out.println("Error occured");
	}

}
