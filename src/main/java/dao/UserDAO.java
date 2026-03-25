package dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.util.*;

import util.DBConnection;
import model.User;


public class UserDAO {

    public boolean registerUser(User user) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "INSERT INTO users(name,email,password) VALUES(?,?,?)";

            PreparedStatement pre = con.prepareStatement(query);

            pre.setString(1,user.getName());
            pre.setString(2,user.getEmail());
            pre.setString(3,user.getPassword());

            int row = pre.executeUpdate();
            return row > 0 ;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean validateUser(String email, String password){
        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM users WHERE email=? AND password=?";

            PreparedStatement pre = con.prepareStatement(sql);

            pre.setString(1, email);
            pre.setString(2, password);

            ResultSet rs = pre.executeQuery();

            return rs.next();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}