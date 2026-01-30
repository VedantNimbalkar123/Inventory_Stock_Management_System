package dao;
import pojos.Product;
import java.util.List;

public interface IProductDao {
    public void addProduct(Product product) throws Exception;
    List<Product> getAllProducts() throws Exception;
    List<Product> getLowStockProducts(int threshold);
}
