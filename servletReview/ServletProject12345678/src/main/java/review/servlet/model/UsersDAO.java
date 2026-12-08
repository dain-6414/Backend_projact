package review.servlet.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import review.servlet.common.JDBCutil;






public class UsersDAO {	
	
	
	public UsersDTO login( UsersDTO dto) {	
		Connection con=null;
		PreparedStatement pstmt=null;
		ResultSet rs=null;	
		UsersDTO resultDto=null;
		
		try {					
			con=JDBCutil.getConnection();			
			pstmt=con.prepareStatement("select * from users where id=? and password=?;");
			pstmt.setString(1, dto.getId());
			pstmt.setString(2, dto.getPassword());			
			rs=pstmt.executeQuery();	

			if(rs.next()) {
				resultDto=new UsersDTO();
				resultDto.setId(  rs.getString("id")  );
				resultDto.setPassword( rs.getString("password"));
				resultDto.setName( rs.getString("name") );
				resultDto.setRole( rs.getString("role") );
			}							
			
		} catch (SQLException e1) {		
			e1.printStackTrace();
		} finally {
			JDBCutil.close(rs, pstmt, con);
		}		
		return  resultDto;		
		
	}
	
	
		
	public void register(UsersDTO dto) {
		Connection con=null;
		PreparedStatement pstmt=null;		
		try {
			con=JDBCutil.getConnection();	
			pstmt=con.prepareStatement("insert into users (id, password, name, role) values ( ?, ?, ?, ? );");
			pstmt.setString(1, dto.getId());
			pstmt.setString(2, dto.getPassword());
			pstmt.setString(3, dto.getName());
			pstmt.setString(4, "user");
			pstmt.executeUpdate();
			
		} catch ( SQLException e1) {		
			e1.printStackTrace();
		} finally {
			JDBCutil.close(pstmt, con);
		}		
	}
	
}
