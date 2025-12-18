package dao;

import model.Item;
import java.util.List;

public interface ItemDAO {

    void addItem(Item item);

    List<Item> getItemsByStatus(String status);

    void updateItemStatus(int itemId, String status);
}
