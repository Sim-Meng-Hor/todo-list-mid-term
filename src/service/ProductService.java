package service;

import model.Product;

import java.sql.SQLException;
import java.util.List;

public interface ProductService {
    void updateById(String id, Product product);
    boolean save(Product product);
    List<Product> findAll();
//    Product getProductById(int id);
    List<Product> getAllProduct();

    boolean DeleteById (int id);
    Product searchById(int id);

    boolean update(Product product) throws SQLException;

    Product getProductById(int id);

}
