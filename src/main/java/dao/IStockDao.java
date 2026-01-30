package dao;

import java.util.List;

import pojos.StockTransaction;

public interface IStockDao {
	 void updateStock(int productId, int qty, String type) throws Exception;
	 List<StockTransaction> getStockHistory();
}
