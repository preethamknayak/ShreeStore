package com.shreestore.dao;

import com.shreestore.model.User;

public interface UserDAO {

    boolean registerUser(User user);

    User getUserByEmail(String email);

    User getUserById(int id);

    boolean updateUser(User user);

    boolean deleteUser(int id);
}