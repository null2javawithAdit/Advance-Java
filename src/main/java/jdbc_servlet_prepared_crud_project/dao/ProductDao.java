package jdbc_servlet_prepared_crud_project.dao;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


import jdbc_servlet_prepared_crud_project.conection.MyJdbcConnection;
import jdbc_servlet_prepared_crud_project.dto.ProductRequestDto;

/**
 * It will communicate with Data base.
 * OR
 * It will give and fetch data or information about product from connected Data base(My SQL).
 * @exception SQLException, ClassNotFoundException, SQLSyntaxErrorException
 * 
 * @author adit
 * @see ProductController, DeleteProductIDByID, DisplayAllProduct, DisplayProductByID, UpdateProductExpdByID
 *
 */



public class ProductDao {
	
	Connection conn = null;
	PreparedStatement ps = null;
	private final String PRODUCT_INSERT_QUERY = "insert into product(productid, name, price, mfd, expd, registrationDateTime) values(?,?,?,?,?,?)";
	private final String DELETE_PRODUCT_BY_ID_QUERY = "delete from product where productid = ?";
	private final String UPDATE_EXPD_BY_ID_QUERY = "update product set expd = ? where productid = ?";
	private final String DISPLAY_PRODUCT_BY_ID_QUERY = "select * from product where productid = ?";
	private final String DISPLAY_ALL_PRODUCT_QUERY = "select * from product";

	
	/**
	 * It is responsible for giving the new data to Data Base.
	 * @param requestDto
	 */
	
	public void registerProductDao(ProductRequestDto requestDto) {

		try(Connection conn = MyJdbcConnection.getMyJdbcConnection();
			PreparedStatement ps = conn.prepareStatement(PRODUCT_INSERT_QUERY);
				) {

			ps.setInt(1, requestDto.getId());
			ps.setString(2, requestDto.getName());
			ps.setDouble(3, requestDto.getPrice());
			ps.setObject(4, requestDto.getMfd());
			ps.setObject(5, requestDto.getExpd());
			ps.setObject(6, LocalDateTime.now());

			int a = ps.executeUpdate();

			String msg = a != 0 ? "Data Stored" : "somthing went wrong";
			System.out.println(msg);
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}

	}
	
	/**
	 * 
	 * It is responsible for updating old Expire date to given Expire date
	 * for specific given id.
	 * 
	 * @param id
	 * @param expd
	 * @return boolean
	 */

	public boolean updateExpdByID(int id, LocalDate expd) {

		try(Connection conn = MyJdbcConnection.getMyJdbcConnection();
			PreparedStatement ps = conn.prepareStatement(UPDATE_EXPD_BY_ID_QUERY);
				) {
			
			ps.setInt(2, id);
			ps.setObject(1, expd);
			int a = ps.executeUpdate();
			return a != 0 ? true : false;

		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
			return false;
		} 

	}
	
	/**
	 * It is responsible for deleting product from data base of given id
	 * @param id
	 * @return boolean
	 */

	public boolean deleteProductByID(int id) {

		try(Connection conn = MyJdbcConnection.getMyJdbcConnection();
			PreparedStatement ps = conn.prepareStatement(DELETE_PRODUCT_BY_ID_QUERY);
				) {
			ps.setInt(1, id);

			int a = ps.executeUpdate();
			return a != 0 ? true : false;
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
			return false;
		} 

	}
	
	/**
	 * It will display all the data of product of given specific id.
	 * 
	 * @param id
	 * @return ProductRequestDto.
	 */

	public ProductRequestDto displayProductbyID(int id) {

		try(Connection conn = MyJdbcConnection.getMyJdbcConnection();
			PreparedStatement ps = conn.prepareStatement(DISPLAY_PRODUCT_BY_ID_QUERY);
				) {
			ps.setInt(1, id);
			
			try(ResultSet rset = ps.executeQuery();){

			if (rset.next()) {

				int pid = rset.getInt("productid");
				String name = rset.getString("name");
				Double price = rset.getDouble("price");
				LocalDate mfd = rset.getDate("mfd").toLocalDate();
				LocalDate expd = rset.getDate("expd").toLocalDate();
				LocalDateTime regTD = rset.getTimestamp("registrationDateTime").toLocalDateTime();

				ProductRequestDto dto = new ProductRequestDto();

				dto.setId(pid);
				dto.setName(name);
				dto.setPrice(price);
				dto.setMfd(mfd);
				dto.setExpd(expd);
				dto.setRegistrationDateTime(regTD);

				return dto;
			}
			}

			return null;
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
			return null;
		} 

	}
	
	/**
	 * It is responsible for the display all the data of all products.
	 * @return List<ProductRequestDto>.
	 */

	public List<ProductRequestDto> displayAllProduct() {

		try(Connection conn = MyJdbcConnection.getMyJdbcConnection();
			PreparedStatement ps = conn.prepareStatement(DISPLAY_ALL_PRODUCT_QUERY);
				){
			
			try(ResultSet rset = ps.executeQuery();){

			List<ProductRequestDto> dtos = new ArrayList<ProductRequestDto>();
			while (rset.next()) {

				int pid = rset.getInt("productid");
				String name = rset.getString("name");
				Double price = rset.getDouble("price");
				LocalDate mfd = rset.getDate("mfd").toLocalDate();
				LocalDate expd = rset.getDate("expd").toLocalDate();
				LocalDateTime regTD = rset.getTimestamp("registrationDateTime").toLocalDateTime();

				ProductRequestDto dto = new ProductRequestDto();

				dto.setId(pid);
				dto.setName(name);
				dto.setPrice(price);
				dto.setMfd(mfd);
				dto.setExpd(expd);
				dto.setRegistrationDateTime(regTD);

				dtos.add(dto);
			}
			
			return dtos;
			}
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
			return null;
		}

	}
	
	/**
	 * Using this method we can give multiple product data to data base instantly.
	 * @param List<ProductRequestDto>
	 * @return int[]
	 */
	
	public int[] createMultipleProduct(List<ProductRequestDto> dtos) {
		
		try(
			Connection conn = MyJdbcConnection.getMyJdbcConnection();
			PreparedStatement ps = conn.prepareStatement(PRODUCT_INSERT_QUERY)
				){
			
			for (ProductRequestDto dto : dtos) {
				
				ps.setInt(1, dto.getId());
				ps.setString(2, dto.getName());
				ps.setDouble(3, dto.getPrice());
				ps.setObject(4, dto.getMfd());
				ps.setObject(5, dto.getExpd());
				ps.setObject(6, LocalDateTime.now());

				ps.addBatch();
			}
			conn.setAutoCommit(false);
			
			int a[] = ps.executeBatch();// int[], a[]---- int a[], b
			
			if(a!=null) {
				conn.commit();
			}else
				conn.rollback();
			
			return a;
			
			
		}catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
			return null;
		}
		
	}
}
