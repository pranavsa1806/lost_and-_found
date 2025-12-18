package service;

import dao.UserDAO;
import dao.UserDAOImpl;
import model.User;

import java.util.Scanner;

public class UserServiceImpl implements UserService {

    private final UserDAO userDAO = new UserDAOImpl();
    private final Scanner sc = new Scanner(System.in);

   
    public int getOrCreateUser() {

        System.out.print("Enter email: ");
        String email = sc.nextLine();

        User existingUser = userDAO.getUserByEmail(email);
        if (existingUser != null) {
            return existingUser.getUserId();
        }

        System.out.print("Enter name: ");
        String name = sc.nextLine();

        System.out.print("Enter phone: ");
        String phone = sc.nextLine();

        User user = new User(name, email, phone);
        return userDAO.addUser(user);
    }
}
