package service;

import dao.ItemDAO;
import dao.ItemDAOImpl;
import model.Item;

import java.util.List;
import java.util.Scanner;

public class ItemServiceImpl implements ItemService {

    private final ItemDAO itemDAO = new ItemDAOImpl();
    private final UserService userService = new UserServiceImpl();
    private final Scanner sc = new Scanner(System.in);

    @Override
    public void reportLostItem() {
        addItem("LOST");
    }

    @Override
    public void reportFoundItem() {
        addItem("FOUND");
    }

    private void addItem(String status) {

        int userId = userService.getOrCreateUser();

        System.out.print("Item name: ");
        String name = sc.nextLine();

        System.out.print("Category: ");
        String category = sc.nextLine();

        System.out.print("Description: ");
        String description = sc.nextLine();

        System.out.print("Location: ");
        String location = sc.nextLine();

        Item item = new Item(name, category, description, location, status, userId);
        itemDAO.addItem(item);
    }

    @Override
    public void viewItems(String status) {
        List<Item> items = itemDAO.getItemsByStatus(status);

        if (items.isEmpty()) {
            System.out.println("No items found.");
            return;
        }

        for (Item item : items) {
            System.out.println(
                item.getItemId() + " | " +
                item.getItemName() + " | " +
                item.getCategory() + " | " +
                item.getLocation()
            );
        }
    }

    @Override
    public void claimItem() {
        System.out.print("Enter item ID to claim: ");
        int itemId = sc.nextInt();
        sc.nextLine();

        itemDAO.updateItemStatus(itemId, "CLAIMED");
    }
}
