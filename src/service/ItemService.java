package service;

public interface ItemService {

    void reportLostItem();
    void reportFoundItem();
    void viewItems(String status);
    void claimItem();
}
