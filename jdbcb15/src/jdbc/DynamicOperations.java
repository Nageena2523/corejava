package jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DynamicOperations {
	
	public void saveEmployee(String name,String dept,long salary,String city) throws SQLException {
		Connection con=JdbcUtil.getConnection();
		try {
			PreparedStatement ptst= con.prepareStatement("insert into employee(name,dept,salary,city) values(?,?,?,?)");
			                 ptst.setString(1, name);
			                 ptst.setString(2, dept);
			                 ptst.setLong(3, salary);
			                 ptst.setString(4, city);
			                 int insertedRows=ptst.executeUpdate();
			                 System.out.println(insertedRows);
		} catch (SQLException e) {
			
			e.printStackTrace();
		}finally {
			con.close();
		}
	}
	public void updateEmployee(String  dept) throws SQLException {
		Connection con=JdbcUtil.getConnection();
		try {
			PreparedStatement ptst= con.prepareStatement("update employee set dept= ? where eid= 5");
			                 
			                ptst.setString(1, dept);
			            int updatedRows=ptst.executeUpdate();
			                 System.out.println(updatedRows);
		} catch (SQLException e) {
			
			e.printStackTrace();
		}finally {
			con.close();
		}
		
	}
	public void DeleteEmployee(int id) throws SQLException {
		Connection con= JdbcUtil.getConnection();
		try {
			PreparedStatement ptst= con.prepareStatement("delete from employee eid where eid= ?");
			ptst.setInt(1, id);
			int DeletedRows=ptst.executeUpdate();
			System.out.println( DeletedRows);
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}finally {
			con.close();
		}
		
	}
	public void readbyidEmployee(int id) throws SQLException {
		Connection con= JdbcUtil.getConnection();
		try {
			PreparedStatement ptst= con.prepareStatement("select * from jdbcb15.employee where eid= ?");
			                  ptst.setInt(1, id);
			ResultSet rs= ptst.executeQuery();
			while(rs.next()) {
			
			int eid= rs.getInt(1);
			String name= rs.getString(2);
			String dept= rs.getString(3);
			long salary= rs.getLong(4);
			String city= rs.getString(5);
			System.out.println("id::"+eid+"name::"+name+"dept::"+dept+"salary::"+salary+"city::"+city);
			}
		} catch (SQLException e) {
			
			e.printStackTrace();
		}finally {
			con.close();
		}
		
	
		
		
	}
	public void readAllEmployee() throws SQLException {
		Connection con= JdbcUtil.getConnection();
		try {
			PreparedStatement ptst= con.prepareStatement("select*from employee");
			ResultSet rs= ptst.executeQuery();
			while(rs.next()) {
				int id= rs.getInt(1);
				String name= rs.getString(2);
				String dept= rs.getString(3);
				long salary=rs.getLong(4);
				String city= rs.getString(5);
				System.out.println("id::" +id+ "name::" +name+ "dept::" +dept+ "salary::" +salary+" city::" +city);
			}
		} catch (SQLException e) {
			
			e.printStackTrace();
		}finally {
			con.close();
		}
		
		
	}
	public void AndEmployee() {
		Connection con= JdbcUtil.getConnection();
		try {
			PreparedStatement ptst= con.prepareStatement("select*from employee where dept='java'and salary>100000");
		                      
			ResultSet rs= ptst.executeQuery();
			while(rs.next()) {
				int id= rs.getInt(1);
				String name= rs.getString(2);
				String dept= rs.getString(3);
				long salary=rs.getLong(4);
				String city= rs.getString(5);
				System.out.println(salary);
				
				
				}
			
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		
	}
	public void orEmployee(String dept,String dept1 ) throws SQLException {
		Connection con= JdbcUtil.getConnection();
		try {
		PreparedStatement ptst = con.prepareStatement("select *from employee where dept= ?or dept= ?");
		   ptst.setString(1, dept);
		   ptst.setString(2, dept1);
		ResultSet rs= ptst.executeQuery();
		while(rs.next()) {
			int id= rs.getInt(1);
			String name= rs.getString(2);
			String deparment= rs.getString(3);
			long salary=rs.getLong(4);
			String city= rs.getString(5);
			System.out.println("id::" +id+ "name::" +name+ "dept::" +deparment+ "salary::" +salary+" city::" +city);
			
		}
		} catch (SQLException e) {
			
			e.printStackTrace();
		}finally {
			con.close();
		}
		
		}
	public void betweenEmployee(long salary,long salary2) throws SQLException {
		Connection con= JdbcUtil.getConnection();
		try {
			PreparedStatement ptst = con.prepareStatement("select*from employee where salary between ? and ?;");
			   ptst.setLong(1, salary);
			   ptst.setLong(2, salary2);
			ResultSet rs= ptst.executeQuery();
			while(rs.next()) {
				int id= rs.getInt(1);
				String name= rs.getString(2);
				String dept= rs.getString(3);
				long sal=rs.getLong(4);
				String city= rs.getString(5);
				System.out.println("id::" +id+ "name::" +name+ "dept::" +dept+ "salary::" +sal+ "city::"+city);
				
			}
			} catch (SQLException e) {
				
				e.printStackTrace();
			}finally {
				con.close();
			}
	
	}
	public void readbydeptEmployee(String dept) throws SQLException {
		Connection con= JdbcUtil.getConnection();
		try {
			PreparedStatement ptst= con.prepareStatement("select * from jdbcb15.employee where dept= ?");
			                  ptst.setString(1, dept);
			ResultSet rs= ptst.executeQuery();
			while(rs.next()) {
			
			int eid= rs.getInt(1);
			String name= rs.getString(2);
			String dept1= rs.getString(3);
			long salary= rs.getLong(4);
			String city= rs.getString(5);
			System.out.println("id::"+eid+"name::"+name+"dept::"+dept1+"salary::"+salary+"city::"+city);
			}
		} catch (SQLException e) {
			
			e.printStackTrace();
		}finally {
			con.close();
		}
		}
	public void likeEmployee(String name) throws SQLException {
		Connection con= JdbcUtil.getConnection();
		try {
			PreparedStatement ptst= con.prepareStatement("select *from employee  where name  like ? ");
			        ptst.setString(1, name);
			
			ResultSet rs= ptst.executeQuery();
			while(rs.next()) {
				int id= rs.getInt(1);
				String ename= rs.getString(2);
				String dept= rs.getString(3);
				long salary= rs.getLong(4);
				String city= rs.getString(5);
				System.out.println("id::"+id+"name::"+ename+ " dept::"+dept+"salary::"+salary+"city::"+city);
				
			}
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}finally {
			con.close();
		}
		
	}
	
	public void groupByEmployee() throws SQLException {
		Connection con= JdbcUtil.getConnection();
		try {
			PreparedStatement ptst= con.prepareStatement(
				"select dept,min(salary),max(salary),avg(salary),sum(salary),count(salary)from employee group by dept;");
			       
			
			ResultSet rs= ptst.executeQuery();
			while(rs.next()) {
				String department=rs.getString(1);
				long min= rs.getLong(2);
				long max =rs.getLong(3);
				long sum= rs.getLong(4);
				double avg= rs.getDouble(5);
				int count= rs.getInt(6);
				
				System.out.println("dept:"+department+"min:"+min+"max:"+max+"sum:"+sum+"avg:"+avg+"count:"+count);
				
			}
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}finally {
			con.close();
		}
		
	   
	    
	    


	           
	}
	public void orderbyemployee(String order) {
		Connection con=JdbcUtil.getConnection();
		PreparedStatement ptst= null;
		try {
			if(order .equals("asc")) {
			 ptst= con.prepareStatement("select*from employee order by salary asc;");
			}else {
				ptst= con.prepareCall("select*from employee order by salary desc;");
			}
			
			
			               
			                   ResultSet rs= ptst.executeQuery();
			                   while(rs.next()) {
			                	
			       				long salary= rs.getLong(4);
			       				
			       				System.out.println("salary:"+salary); 
			       			
			                	   
			                   }
		} catch (SQLException e) {
		
			e.printStackTrace();
		}
	}
	
	
public static void main(String[] args) throws SQLException {
	 DynamicOperations dop=new  DynamicOperations();
	// dop.saveEmployee("BB", "python", 130000L, "chennai");
	     //dop.updateEmployee("python");
	      // dop.DeleteEmployee(12);
	      //dop.readbyidEmployee(5);
	      //dop.readAllEmployee();
	      //dop.AndEmployee();
	       //dop.orEmployee("java","aws");
	       //dop.betweenEmployee(15000L,100000L);
	       //dop.readbydeptEmployee("java");
	        //dop.likeEmployee("%u%");
	         //dop.groupByEmployee( );
	          dop.orderbyemployee("desc");
	          // dop.employeeasc();
	 
	      
	       
	       
	 
}
}
