package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import pojos.StockTransaction;
import utility.DBUtility;

public class StockDaoImpl implements IStockDao {

    @Override
    public void updateStock(int productId, int qty, String type) throws Exception {

        if (!type.equalsIgnoreCase("IN") && !type.equalsIgnoreCase("OUT")) {
            throw new IllegalArgumentException("Invalid stock type");
        }

        try (Connection con = DBUtility.getConnection()) {

            con.setAutoCommit(false); //

            String updateSql = type.equalsIgnoreCase("IN")
                    ? "UPDATE products SET quantity = quantity + ? WHERE product_id=?"
                    : "UPDATE products SET quantity = quantity - ? WHERE product_id=? AND quantity >= ?";

            try (PreparedStatement ps = con.prepareStatement(updateSql)) {

                ps.setInt(1, qty);
                ps.setInt(2, productId);

                if (type.equalsIgnoreCase("OUT")) {
                    ps.setInt(3, qty);
                }

                int rows = ps.executeUpdate();
                if (rows == 0) {
                    throw new Exception("Insufficient stock or invalid product");
                }
            }

            try (PreparedStatement ps2 = con.prepareStatement(
                    "INSERT INTO stock_transactions(product_id, change_qty, txn_type) VALUES (?,?,?)")) {

                ps2.setInt(1, productId);
                ps2.setInt(2, qty);
                ps2.setString(3, type.toUpperCase());
                ps2.executeUpdate();
            }

            con.commit(); // ✅ success

        } catch (Exception e) {
            throw e;
        }
    }

    @Override
    public List<StockTransaction> getStockHistory() {

        List<StockTransaction> historyList = new ArrayList<>();

        String sql = "SELECT * FROM stock_transactions ORDER BY txn_date DESC";

        try (Connection con = DBUtility.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                StockTransaction st = new StockTransaction();
                st.setTransactionId(rs.getInt("txn_id"));
                st.setProductId(rs.getInt("product_id"));
                st.setChangeQty(rs.getInt("change_qty"));
                st.setTransactionType(rs.getString("txn_type"));
                st.setTransactionDate(rs.getTimestamp("txn_date"));

                historyList.add(st);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return historyList;
    }
}
