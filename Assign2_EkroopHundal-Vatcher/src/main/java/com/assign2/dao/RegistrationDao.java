package com.assign2.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RegistrationDao {

// method for inserting values to db using preparedstatement.
	public int registrationDao(com.assign2.model.Registration rt) throws ClassNotFoundException {
		
		// create SQL statement
		String INSERT_USERS_SQL = "INSERT INTO Registrations(user_name, password, retype_password, mobile_number, email_id) "
				+ "VALUES(?, ? ,?, ?, ?)";
		int result = 0;
		Class.forName("com.mysql.cj.jdbc.Driver");

//		try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/week6", "root",
//				"YourPass")) {
		try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/cpan368", "cpan368_ekroophundal_vatcher",
				"class123")) {
			// prepared statements..
			// week6 is schema/db name - change as per your db, "root" remains same , your
			// pass as per ur db
			PreparedStatement ps = connection.prepareStatement(INSERT_USERS_SQL);
			ps.setString(1, rt.getUsername());
			ps.setString(2, rt.getPassword());
			ps.setString(3, rt.getRetypePassword());
			ps.setString(4, rt.getMobile());
			ps.setString(5, rt.getEmail());

			System.out.println(ps);
			result = ps.executeUpdate();
		} catch (SQLException e) {
			printSQLException(e);
		}
		return result;
	}
	
	public void selectAllUsers() throws ClassNotFoundException {

	    String SELECT_SQL = "SELECT user_name, password, retype_password, mobile_number, email_id "
	    		+ "FROM Registrations";

	    Class.forName("com.mysql.cj.jdbc.Driver");

//		try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/week6", "root",
//				"YourPass")) {
	    try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/cpan368", "cpan368_ekroophundal_vatcher",
				"class123");
	         PreparedStatement ps = connection.prepareStatement(SELECT_SQL);
	         java.sql.ResultSet rs = ps.executeQuery()) {

	        while (rs.next()) {
	        	System.out.println("---------------------------------------------------");
	            System.out.println("Username: " + rs.getString("username"));
	            System.out.println("Password: " + rs.getString("password"));
	            System.out.println("Retype Password: " + rs.getString("retype_password"));
	            System.out.println("Mobile: " + rs.getString("mobile_number"));
	            System.out.println("Email: " + rs.getString("email_id"));
	            System.out.println("---------------------------------------------------");
	        }

	    } catch (SQLException e) {
	        printSQLException(e);
	    }
	}

	private void printSQLException(SQLException ex) {
		for (Throwable e : ex) {
			if (e instanceof SQLException) {

				e.printStackTrace(System.err);
				System.err.println("SQLState: " + ((SQLException) e).getSQLState());
				System.err.println("Error Code: " + ((SQLException) e).getErrorCode());
				System.err.println("Message: " + e.getMessage());
				Throwable t = ex.getCause();
				while (t != null) {
					System.out.println("Cause: " + t);
					t = t.getCause();

				}
			}

		}

	}
}
