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
import java.util.List;

 
public class AddProductServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;
	protected void doPost(HttpServletRequest req, HttpServletResponse res)
	        throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("loggedUser") == null) {
            res.sendRedirect("login.html");
            return;
        }

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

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

            ProductDaoImpl dao = new ProductDaoImpl();
            dao.addProduct(product);   // ✅ add product

            // ✅ fetch all products
            List<Product> list = dao.getAllProducts();

            // ✅ HTML RESPONSE
            out.println("<html><body>");
            out.println("<h2 style='color:green'>Product added successfully</h2>");

            out.println("<table border='1' cellpadding='8'>");
            out.println("<tr><th>ID</th><th>Name</th><th>Price</th><th>Quantity</th></tr>");

            for (Product p : list) {
                out.println("<tr>");
                out.println("<td>" + p.getProductId() + "</td>");
                out.println("<td>" + p.getProductName() + "</td>");
                out.println("<td>" + p.getPrice() + "</td>");
                out.println("<td>" + p.getQuantity() + "</td>");
                out.println("</tr>");
            }

            out.println("</table>");
            out.println("<br><a href='dashboard'>⬅ Back to Dashboard</a>");
            out.println("</body></html>");

        } catch (Exception e) {
            e.printStackTrace();
            out.println("<h3 style='color:red'>Error adding product</h3>");
        }
    }
}