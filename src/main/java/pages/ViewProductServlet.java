package pages;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import dao.ProductDaoImpl;
import pojos.Product;

@WebServlet("/viewProducts")
public class ViewProductServlet extends HttpServlet {

  
	private static final long serialVersionUID = 1L;

	@Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("loggedUser") == null) {
            res.sendRedirect("login.html");
            return;
        }

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        try {
            List<Product> list = new ProductDaoImpl().getAllProducts();

            out.println("<h2>Products</h2>");

            for (Product p : list) {
                out.println(
                        p.getProductId() + " | " +
                        p.getProductName() + " | " +
                        p.getPrice() + " | " +
                        p.getQuantity() + "<br>"
                );
            }

            out.println("<br><a href='dashboard'>Back to Dashboard</a>");

        } catch (Exception e) {
            e.printStackTrace();
            out.println("Error loading products");
        }
    }
}
