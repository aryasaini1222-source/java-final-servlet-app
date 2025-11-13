package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import util.DBConnection;
import model.User;

public class UserDAO {

    public boolean saveUser(User user) {
        boolean status = false;

        try {
            Connection con = DBConnection.getConnection();
            String query = "INSERT INTO users(name, email, mobile) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);
            
            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getMobile());

            int i = ps.executeUpdate();
            if (i > 0)
                status = true;

        } catch (Exception e) {
            System.out.println(e);
        }

        return status;
    }
}
