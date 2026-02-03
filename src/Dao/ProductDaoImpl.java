package Dao;

import Config.DbConfig;
import model.Priority;
import model.Product;
import model.Status;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.SimpleTimeZone;


public class ProductDaoImpl implements ProductDao {

    private final Connection conn;

    public ProductDaoImpl() {
        conn = DbConfig.getInstance();
    }

    @Override
    public int updateByID(String id, Product product) throws SQLException {
        // Define SQL
        final String SQL = """
                UPDATE product
                SET title = ?, description = ?, status = ?, priority = ?, due_date = ?, is_completed = ?, category =?
                """;

        PreparedStatement pstmt = conn.prepareStatement(SQL);
        pstmt.setString(1, product.getTitle());
        pstmt.setString(2, product.getDescription());
        pstmt.setString(3, product.getStatus().name());
        pstmt.setString(4, product.getPriority().name());
        LocalDate dueDate = product.getDueDate();
        if (dueDate != null) {
            pstmt.setDate(5, java.sql.Date.valueOf(dueDate));
        } else {
            pstmt.setNull(5, Types.DATE);
        }
        pstmt.setBoolean(6, product.getIsCompleted());
        pstmt.setString(7,product.getCategory());
        return pstmt.executeUpdate();
    }

    @Override
    public int save(Product product)  {
     try {
         // TODO
         // Create Statement Object
         final String SQL = """
                    INSERT INTO product
                    (title, description, status, priority, due_date, is_completed, category, deleted,create_date)
                    VALUES (?, ?, ?, ?, ?, ?, ?, ?,?)
                """;
         PreparedStatement pstmt = conn.prepareStatement(SQL);

         pstmt.setString(1, product.getTitle());
         pstmt.setString(2, product.getDescription());
         pstmt.setString(3, product.getStatus() != null ? product.getStatus().name() : "NOT_STARTED"); // status
         pstmt.setString(4, product.getPriority() != null ? product.getPriority().name() : "LOW");    // priority

         if (product.getDueDate() != null) {
             pstmt.setDate(5, java.sql.Date.valueOf(product.getDueDate()));
         } else {
             pstmt.setNull(5, java.sql.Types.DATE);
         }
         pstmt.setBoolean(6, product.getIsCompleted());                  // is_completed
         pstmt.setString(7, product.getCategory());

         // category
         pstmt.setBoolean(8, product.getDeleted());                    // deleted
         pstmt.setDate(9, Date.valueOf(LocalDate.now()));

         // Eexcute Update
         return pstmt.executeUpdate();
     }catch (SQLException e){
         throw  new RuntimeException(e);
     }
    }

    @Override
    public List<Product> findAll() throws SQLException {

        // Step 4: Create Statement Object
        Statement statement = conn.createStatement();

        // Step 5: Execute SQL or Query
        final String SQL = """
                SELECT *
                FROM product
                WHERE deleted = false
                ORDER BY id
                """;
        ResultSet rs = statement.executeQuery(SQL);

        // Step 6: Process ResultSet
        List<Product> productList = new ArrayList<>();
        while (rs.next()) {
            Product product = new Product();

            product.setId(rs.getInt("id"));
            product.setTitle(rs.getString("title"));
            product.setDescription(rs.getString("description"));
            String statusStr = rs.getString("status");
            product.setStatus(statusStr != null ? Status.valueOf(statusStr) : Status.NOT_STARTED);

            String priorityStr = rs.getString("priority");
            product.setPriority(priorityStr != null ? Priority.valueOf(priorityStr) : Priority.LOW);

            java.sql.Date dueDate = rs.getDate("due_date");
            product.setDueDate(dueDate != null ? dueDate.toLocalDate() : null);
            String dueYear = (product.getDueDate() != null) ? String.valueOf(product.getDueDate().getYear()) : "";
            product.setCreateDate(rs.getTimestamp("create_date").toLocalDateTime());
            product.setCompleted(rs.getBoolean("is_completed"));
            product.setCategory(rs.getString("category"));
            product.setDeleted(rs.getBoolean("deleted"));
            productList.add(product);
        }
        return productList;
    }

    @Override
    public int DeleteById(int id) throws Exception {
        final String SQL = """
                DELETE FROM product
                WHERE id = ?
                """;
        PreparedStatement pstmt = conn.prepareStatement(SQL);
        pstmt.setInt(1,id);

        return pstmt.executeUpdate();
    }

    @Override
    public Product searchById(int id) throws SQLException {
        final String SQL = """
                SELECT * FROM product WHERE id = ?
                """;
        PreparedStatement pstm = conn.prepareStatement(SQL);
        pstm.setInt(1,id);
        ResultSet rs = pstm.executeQuery();
        if(rs.next()){
            System.out.println("Product Found ! " );
            Product product = new Product();

            product.setId(rs.getInt("id"));
            product.setTitle(rs.getString("title"));
            product.setDescription(rs.getString("description"));
            String statusStr = rs.getString("status");
            product.setStatus(statusStr != null ? Status.valueOf(statusStr) : Status.NOT_STARTED);

            String priorityStr = rs.getString("priority");
            product.setPriority(priorityStr != null ? Priority.valueOf(priorityStr) : Priority.LOW);

            java.sql.Date dueDate = rs.getDate("due_date");
            product.setDueDate(dueDate != null ? dueDate.toLocalDate() : null);
            String dueYear = (product.getDueDate() != null) ? String.valueOf(product.getDueDate().getYear()) : "";
            product.setCreateDate(rs.getTimestamp("create_date").toLocalDateTime());
            product.setCompleted(rs.getBoolean("is_completed"));
            product.setCategory(rs.getString("category"));
            product.setDeleted(rs.getBoolean("deleted"));
            return product;
        }

      return null;
    }

    @Override
    public int update(Product product) throws SQLException {
        final String SQL = """
            UPDATE product
            SET title = ?,
                description = ?,
                due_date = ?,
                status = ?,
                priority = ?,
                is_completed = ?
            WHERE id = ? AND deleted = false
            """;

        PreparedStatement pstmt = conn.prepareStatement(SQL);
        pstmt.setString(1, product.getTitle());
        pstmt.setString(2, product.getDescription());
        pstmt.setDate(3, Date.valueOf(product.getDueDate()));
        pstmt.setString(4, product.getStatus().name());
        pstmt.setString(5, product.getPriority().name());
        pstmt.setBoolean(6, product.getIsCompleted());
        pstmt.setInt(7, product.getId());
        return pstmt.executeUpdate();
    }


}





