package dao;

import model.User;

public interface UserDAO {

    int addUser(User user);        // returns generated user_id
    User getUserByEmail(String email);
}
