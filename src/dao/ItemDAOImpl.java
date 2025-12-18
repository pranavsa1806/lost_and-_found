package dao;

import model.Item;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ItemDAOImpl implements ItemDAO {


    public void addItem(Item item) {
        String sql = """
            INSERT INTO items(item_name, category, description, location, status, user_id)
            VALUES (?, ?, ?, ?, ?, ?)
        """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, item.getItemName());
            ps.setString(2, item.getCategory());
            ps.setString(3, item.getDescription());
            ps.setString(4, item.getLocation());
            ps.setString(5, item.getStatus());
            ps.setInt(6, item.getUserId());

            ps.executeUpdate();
            System.out.println("Item added successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

   
    public List<Item> getItemsByStatus(String status) {
        List<Item> items = new ArrayList<>();
        String sql = "SELECT * FROM items WHERE status=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Item item = new Item();
                item.setItemId(rs.getInt("item_id"));
                item.setItemName(rs.getString("item_name"));
                item.setCategory(rs.getString("category"));
                item.setDescription(rs.getString("description"));
                item.setLocation(rs.getString("location"));
                item.setStatus(rs.getString("status"));
                item.setUserId(rs.getInt("user_id"));

                items.add(item);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return items;
    }

    @Override
    public void updateItemStatus(int itemId, String status) {
        String sql = "UPDATE items SET status=? WHERE item_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, itemId);

            ps.executeUpdate();
            System.out.println("Item status updated!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
