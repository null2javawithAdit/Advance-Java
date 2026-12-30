package jdbc_servlet_prepared_crud_project.services;

import jdbc_servlet_prepared_crud_project.dao.ProductDao;
import jdbc_servlet_prepared_crud_project.dto.ProductRequestDto;

public class ProductServices {
	
	ProductDao productDao = new ProductDao();
	
	public void registerProductServices(ProductRequestDto requestDto) {
		
		productDao.registerProductDao(requestDto);
		
	}

}
