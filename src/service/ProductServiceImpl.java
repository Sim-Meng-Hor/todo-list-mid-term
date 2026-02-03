package service;

import Dao.ProductDao;
import Dao.ProductDaoImpl;
import Util.ViewUtil;
import model.Product;

import java.sql.SQLException;
import java.util.List;

public class ProductServiceImpl implements ProductService {

    private final ProductDao productDao;
    public ProductServiceImpl(ProductDaoImpl productDao){
        this.productDao = new ProductDaoImpl();
    }

    @Override
    public void updateById(String id, Product product) {
        
    }

    @Override
    public boolean save(Product product) {
        try {
            int affectedRow = productDao.save(product);
            if (affectedRow < 1){
                throw new RuntimeException("save operation failed");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return false;
    }

    @Override
    public List<Product> findAll() {
        try {
            return productDao.findAll();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

//    @Override
//    public Product getProductById(int id) {
//        return productDao.
//    }

    @Override
    public List<Product> getAllProduct() {
        return List.of();
    }

    @Override
    public boolean DeleteById(int id) {
        try {
            return productDao.DeleteById(id)> 0;
        }catch (SQLException e){
            System.out.println("❌ Delete error: " + e.getMessage());
            return false;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Product searchById(int id) {
        try {

            return productDao.searchById(id);

        }catch (SQLException e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean update(Product product){
        try {
            return productDao.update(product) > 0;

        }catch (SQLException e){
            throw new RuntimeException(e);
        }
    }


    @Override
    public Product getProductById(int id) {
        return null;
    }


}
