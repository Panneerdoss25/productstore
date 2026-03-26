package dao;


import entity.Product;
import util.DBConnection;

import java.sql.*;

public class ProductDAO {

    public void addProduct(Product p) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO product(name,price,category_id) VALUES(?,?,?)");

            ps.setString(1, p.getName());
            ps.setDouble(2, p.getPrice());
            ps.setInt(3, p.getCategoryId());

            ps.executeUpdate();
            System.out.println("Product Added");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewProducts() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(
                    "SELECT * FROM product");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " " +
                        rs.getString("name") + " " +
                        rs.getDouble("price") + " " +
                        rs.getInt("category_id"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateProduct(Product p) {
        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "UPDATE product SET name=?, price=?, category_id=? WHERE id=?");

            ps.setString(1, p.getName());
            ps.setDouble(2, p.getPrice());
            ps.setInt(3, p.getCategoryId());
            ps.setInt(4, p.getId());

            ps.executeUpdate();
            System.out.println("Updated");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteProduct(int id) {
        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "DELETE FROM product WHERE id=?");

            ps.setInt(1, id);
            ps.executeUpdate();

            System.out.println("Deleted");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}