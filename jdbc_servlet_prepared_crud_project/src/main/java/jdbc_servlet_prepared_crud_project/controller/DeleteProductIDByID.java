package jdbc_servlet_prepared_crud_project.controller;

import jdbc_servlet_prepared_crud_project.dao.ProductDao;

public class DeleteProductIDByID {
	
	public static void main(String[] args) {
		
		ProductDao dao = new ProductDao();
		
		boolean a = dao.deleteProductByID(102);
		String msg = a?"Product Deleted":"ID is wrong or Something went wrong";
		System.out.println(msg);
		
	}

}
