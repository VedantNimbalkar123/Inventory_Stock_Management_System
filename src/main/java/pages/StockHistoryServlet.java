package pages;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import dao.IStockDao;
import dao.StockDaoImpl;
import pojos.StockTransaction;

@WebServlet("/stockHistory")
public class StockHistoryServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	@Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("loggedUser") == null) {
            res.sendRedirect("login.html");
            return;
        }

        try {
            IStockDao dao = new StockDaoImpl();
            List<StockTransaction> historyList = dao.getStockHistory();

            req.setAttribute("historyList", historyList);


            req.getRequestDispatcher("stockHistory.jsp").forward(req, res);

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
