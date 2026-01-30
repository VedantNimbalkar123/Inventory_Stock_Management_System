package pages;

import jakarta.servlet.ServletException;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import pojos.User;

import java.io.IOException;

import dao.UserDaoImpl;



public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		try { 
			String email = req.getParameter("email").trim();
			String password = req.getParameter("password").trim();


	            User u = new UserDaoImpl().login(email, password);

	            if (u != null) {
	                req.getSession().setAttribute("loggedUser",u);
	                res.sendRedirect("dashboard");
	            } else {
	                res.getWriter().println("Invalid Login");
	            }
	    }catch (Exception e) {
	            e.printStackTrace();
	        }
}


}