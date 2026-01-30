package pages;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import dao.IStockDao;
import dao.StockDaoImpl;

@WebServlet("/updateStock")
public class UpdateStockServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

 
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("loggedUser") == null) {
            res.sendRedirect("login.html");
            return;
        }

        req.getRequestDispatcher("update.html").forward(req, res);
    }


    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        try {
            int productId = Integer.parseInt(req.getParameter("productId"));
            int qty = Integer.parseInt(req.getParameter("quantity"));
            String type = req.getParameter("type"); // IN or OUT

            IStockDao dao = new StockDaoImpl();
            dao.updateStock(productId, qty, type);

            out.println("<h3>Stock updated successfully</h3>");
            out.println("<a href='dashboard'>Go to Dashboard</a>");

        } catch (Exception e) {
            e.printStackTrace();
            out.println("Error updating stock: " + e.getMessage());
        }
    }
}
