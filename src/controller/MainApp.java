package controller;

import service.ItemService;
import service.ItemServiceImpl;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        ItemService itemService = new ItemServiceImpl();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\nLOST & FOUND PORTAL");
            System.out.println("1. Report Lost Item");
            System.out.println("2. Report Found Item");
            System.out.println("3. View Lost Items");
            System.out.println("4. View Found Items");
            System.out.println("5. Claim Item");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> itemService.reportLostItem();
                case 2 -> itemService.reportFoundItem();
                case 3 -> itemService.viewItems("LOST");
                case 4 -> itemService.viewItems("FOUND");
                case 5 -> itemService.claimItem();
                case 6 -> {
                    System.out.println("Thank you for using Lost & Found Portal!");
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice. Try again!");
            }
        }
    }
}
