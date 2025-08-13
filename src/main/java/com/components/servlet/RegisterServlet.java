package com.components.servlet;

import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Properties;
import java.util.InputMismatchException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class RegisterServlet
 */
@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
	
	private static final long serialVersionUID = 1L;
	
	private static final String query = "INSERT INTO bookdata(bookname, bookedition, bookprice) values(?,?,?)";
	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter printWriter = response.getWriter();	
		response.setContentType("text/html");
		
		String bookName = "";
		String bookEdition = "";
		float bookPrice = 0.0f;
		
		try {
			bookName = request.getParameter("bookName");
			bookEdition = request.getParameter("bookEdition");
			bookPrice = Float.parseFloat(request.getParameter("bookPrice"));
		}
		catch(InputMismatchException e) {
			// was thinking to display on website that the input aren't proper.
		}
		
		// load JDBC driver
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		}
		catch(ClassNotFoundException e) {
			e.printStackTrace();
		}
		Properties props = new Properties();
		InputStream input = getClass().getClassLoader().getResourceAsStream("db.properties");
		props.load(input);

		String url = props.getProperty("db.url");
		String user = props.getProperty("db.username");
		String pass = props.getProperty("db.password");

		try (Connection con = DriverManager.getConnection(url, user, pass);
				
				PreparedStatement ps = con.prepareStatement(query);) {
		    	
			ps.setString(1, bookName);
			ps.setString(2, bookEdition);
			ps.setFloat(3, bookPrice);
			
			int count = ps.executeUpdate();
			
			if(count == 1) {
				printWriter.println("<h2> Record is Registered Successfully!</h2>");
			}
			else {
				printWriter.println("<h2> Try again please!</h2>");			
			}
		}
		
		catch(SQLException e) {
			e.printStackTrace();
		}
		
		catch(Exception e) {
			e.printStackTrace();
		}

	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
