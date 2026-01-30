package pages;


import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import pojos.Product;
import dao.ProductDaoImpl;

import java.io.IOException;
import java.io.PrintWriter;

 
public class AddProductServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;
	protected void doPost(HttpServletRequest req, HttpServletResponse res)
	        throws ServletException, IOException {

		 res.setContentType("text/html");
		    PrintWriter out = res.getWriter();
		
		    HttpSession session = req.getSession(false);
		    if (session == null || session.getAttribute("loggedUser") == null) {
		        res.sendRedirect("login.html");
		        return;
		    }

		    try {
		    	String name = req.getParameter("productName");
		    	String priceStr = req.getParameter("price");
		    	String qtyStr = req.getParameter("quantity");

		        if (name == null || priceStr == null || qtyStr == null) {
		            throw new IllegalArgumentException("Form data missing");
		        }

		        Product product = new Product();
		        product.setProductName(name.trim());
		        product.setPrice(Double.parseDouble(priceStr));
		        product.setQuantity(Integer.parseInt(qtyStr));

		        new ProductDaoImpl().addProduct(product);

		        out.println("Product added successfully");

		    } catch (Exception e) {
		        e.printStackTrace();
		        out.println("Error adding product: " + e.getMessage());
		    }
		}
}
