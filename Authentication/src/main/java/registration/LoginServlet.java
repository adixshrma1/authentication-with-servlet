package registration;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		
		HttpSession session = request.getSession();

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/school", "root", "Aditya@sql0");
			
			Statement stmt = conn.createStatement();
			
			String query = "select * from users where email='" + email + "' and password='"+ password +"' ";
			
			ResultSet rs = stmt.executeQuery(query);
			
			if(rs.next()) {
				session.setAttribute("name", rs.getString("username"));
				response.sendRedirect("index.jsp");
			} else {
				request.setAttribute("status", "failed");
				request.getRequestDispatcher("login.jsp").forward(request, response);
			}
			
			stmt.close();
			conn.close();
			
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}

}
