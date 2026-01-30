package dao;

import pojos.Product;
import utility.DBUtility;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductDaoImpl implements IProductDao {

    public void addProduct(Product p) throws Exception {
        Connection con = DBUtility.getConnection();
        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO products(product_name,price,quantity) VALUES(?,?,?)");
        ps.setString(1, p.getProductName());
        ps.setDouble(2, p.getPrice());
        ps.setInt(3, p.getQuantity());
        int rows = ps.executeUpdate();
        if (rows == 0) {
            throw new Exception("Product not inserted");
        }
    }
    

    public List<Product> getAllProducts() throws Exception {
        List<Product> list = new ArrayList<>();
        Connection con = DBUtility.getConnection();
        ResultSet rs = con.createStatement()
            .executeQuery("SELECT * FROM products");
        while (rs.next()) {
            Product p = new Product();
            p.setProductId(rs.getInt("product_id"));
            p.setProductName(rs.getString("product_name"));
            p.setPrice(rs.getDouble("price"));
            p.setQuantity(rs.getInt("quantity"));
            list.add(p);
        }
        return list;
    }


	@Override
	public List<Product> getLowStockProducts(int threshold) {
		List<Product> lowStockList = new ArrayList<>();

	    try {
	        Connection con = DBUtility.getConnection();

	        String sql = "SELECT * FROM products WHERE quantity < ?";
	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setInt(1, threshold);

	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {
	            Product product = new Product();
	            product.setProductId(rs.getInt("product_id"));
	            product.setProductName(rs.getString("product_name"));
	            product.setPrice(rs.getDouble("price"));
	            product.setQuantity(rs.getInt("quantity"));

	            lowStockList.add(product);
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return lowStockList;
	}




}

