/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

/**
 *
 * @author mahar
 */
import java.util.ArrayList;
import model.User;

public class AuthService {

    private ArrayList<User> daftarUser = new ArrayList<>();

    public boolean register(User user) {

        for (User u : daftarUser) {

            if (u.getUsername().equals(user.getUsername())) {

                return false;

            }

        }

        daftarUser.add(user);

        return true;

    }

    public User login(String username, String password) {

        for (User u : daftarUser) {

            if (u.getUsername().equals(username)
                    && u.getPassword().equals(password)) {

                return u;

            }

        }

        return null;

    }
}
