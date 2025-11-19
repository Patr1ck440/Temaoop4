package ro.emanuel.dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import ro.emanuel.helper.DBHelper;
import ro.emanuel.pojo.Dulap;

public class DulapDAO {
	
	public static Dulap getDulapById(int id) throws ClassNotFoundException, SQLException {
		
		Connection con = DBHelper.getConnection();
		
		String q = "select * from `tb_dulap` where id = " + id;
		Statement s = con.createStatement();
		
		ResultSet rs = s.executeQuery(q);
		
		
		boolean exists = rs.next();
		
		if(exists == true) {
			return new Dulap(rs.getInt("id"), rs.getInt("sertare"), rs.getString("culoare"));
		}
		
		return null;
			
	}
}