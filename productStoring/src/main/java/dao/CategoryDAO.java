package dao;

import entity.Category;
import util.DBConnection;

import java.sql.*;

public class CategoryDAO {

    public void addCategory(Category c) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("INSERT INTO category(name) VALUES(?)");

            ps.setString(1, c.getName());
            ps.executeUpdate();

            System.out.println("Category Added");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewCategories() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM category");

            while (rs.next()) {
                System.out.println(rs.getInt(1) + " " + rs.getString(2));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateCategory(int id, String name) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                    "UPDATE category SET name=? WHERE id=?");

            ps.setString(1, name);
            ps.setInt(2, id);

            ps.executeUpdate();
            System.out.println("Updated");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteCategory(int id) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                    "DELETE FROM category WHERE id=?");

            ps.setInt(1, id);
            ps.executeUpdate();

            System.out.println("Deleted");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}