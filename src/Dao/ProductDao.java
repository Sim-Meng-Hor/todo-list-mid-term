package Dao;

import model.Product;

import java.sql.SQLException;
import java.util.List;

public interface ProductDao {
    // 1. Operation : Update an existing record by code in database
    // 2. Expected return value : affected row number
    // 3. Parameters: id, title, category, status, priority
    int updateByID (String id, Product product) throws SQLException;

    // 1. Operation: Insert a new record into database
    // 2. Expected return value -> affected row number
    // 3. parameters
    int save(Product product) throws SQLException;
    // 1. Operation : Read All Records From Database
    // 2. Expected return value
    // 3. Parameters
    List<Product> findAll() throws SQLException;

    // 1. Operation : Delete a record by id
    // 2. Expected return value -> affected row number
    // 3. Parameters : code
    int DeleteById (int id) throws Exception;

    Product searchById(int id) throws SQLException;

    int update(Product product) throws SQLException;










}
