package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import pojos.User;
import utility.DBUtility;

public class UserDaoImpl implements IUserDao {

	public User login(String email, String password) throws Exception {
		Connection con = DBUtility.getConnection();
        PreparedStatement ps = con.prepareStatement(
            "SELECT * FROM users WHERE email=? AND password=?");
        ps.setString(1, email);
        ps.setString(2, password);
        
        
        ResultSet rs=ps.executeQuery();
        if(rs.next()) {
        	User u= new User();
        	u.setUserId(rs.getInt("user_id"));
        	u.setName(rs.getString("name"));
        	u.setEmail(rs.getString("email"));
            u.setRole(rs.getString("role"));
            return u;
        }
		return null;

	}

	@Override
	public User validateUser(String email, String password) throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

}
