package jdbc_servlet_prepared_crud_project.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;

import jdbc_servlet_prepared_crud_project.conection.MyJdbcConnection;
import jdbc_servlet_prepared_crud_project.dto.ProductRequestDto;

public class ProductDao {

	Connection conn = null;
	PreparedStatement ps = null;
	private final String PRODUCT_INSERT_QUERY = "insert into product(productid, name, price, mfd, expd, registrationDateTime) values(?,?,?,?,?,?)";
	private final String DELETE_PRODUCT_BY_ID_QUERY = "delete from product where productid = ?";
	private final String UPDATE_EXPD_BY_ID_QUERY = "update product set expd = ? where productid = ?";
	private final String DISPLAY_PRODUCT_BY_ID_QUERY = "select * from product where productid = ?";
	private final String DISPLAY_ALL_PRODUCT_QUERY = "select * from product";

	public void registerProductDao(ProductRequestDto requestDto) {

		try {
			conn = MyJdbcConnection.getMyJdbcConnection();

			ps = conn.prepareStatement(PRODUCT_INSERT_QUERY);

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
		} finally {

			if (conn != null) {
				try {
					conn.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
			if (ps != null) {
				try {
					ps.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}

		}

	}

	public boolean updateExpdByID(int id, LocalDate expd) {

		try {
			conn = MyJdbcConnection.getMyJdbcConnection();

			ps = conn.prepareStatement(UPDATE_EXPD_BY_ID_QUERY);
			ps.setInt(2, id);
			ps.setObject(1, expd);
			int a = ps.executeUpdate();
			return a != 0 ? true : false;

		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
			return false;
		} finally {

			if (conn != null) {
				try {
					conn.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
			if (ps != null) {
				try {
					ps.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}

		}

	}

	public boolean deleteProductByID(int id) {

		try {
			conn = MyJdbcConnection.getMyJdbcConnection();

			ps = conn.prepareStatement(DELETE_PRODUCT_BY_ID_QUERY);
			ps.setInt(1, id);

			int a = ps.executeUpdate();
			return a != 0 ? true : false;
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
			return false;
		} finally {

			if (conn != null) {
				try {
					conn.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
			if (ps != null) {
				try {
					ps.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}

		}

	}

	public ProductRequestDto displayProductbyID(int id) {

		try {
			conn = MyJdbcConnection.getMyJdbcConnection();

			ps = conn.prepareStatement(DISPLAY_PRODUCT_BY_ID_QUERY);
			ps.setInt(1, id);
			ResultSet rset = ps.executeQuery();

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

			return null;
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
			return null;
		} finally {

			try {
				conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}

			try {
				ps.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}

		}

	}

	public ProductRequestDto displayAllProduct() {

		try {
			conn = MyJdbcConnection.getMyJdbcConnection();

			ps = conn.prepareStatement(DISPLAY_ALL_PRODUCT_QUERY);
			ResultSet rset = ps.executeQuery();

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

				return dto;
			}

			return null;
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
			return null;
		} finally {

			try {
				conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}

			try {
				ps.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}

		}

	}
}
