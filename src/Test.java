import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;



public class Test {

	public static void main(String[] args) {
		Connection connection=null;
		Statement statement=null;
		ResultSet resultset=null;
		
		//Step 1. Load and Register the Driver
		try {
			//Step 1. Load and Register the Driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver Loaded");
			
			//Step 2. Establish the connection with database
		    String url="jdbc:mysql://localhost:3306/ineuron";
		    String username="root";
		    String password="root";
		    connection=DriverManager.getConnection(url,username,password);
		    System.out.println("Connection established...");
		    System.out.println("the implemented class is :: "+connection.getClass().getName());
		    
		    //Step 3. Create statement object and execute the query
		    String sql="select sid,sname,sage,saddr from student";
		    statement=connection.createStatement();
		    System.out.println("the implemented class is :: "+statement.getClass().getName());
		    
		    resultset=statement.executeQuery(sql);
		    System.out.println("the implemented class is :: "+resultset.getClass().getName());
		    
		    //Step 4. Process the resultset
		    System.out.println("SID\tSNAME\tSAGE\tSADDRESS");
		    while(resultset.next()) {
		    	Integer sid=resultset.getInt(1);
		    	String sname=resultset.getString(2);
		    	Integer sage=resultset.getInt(3);
		    	String saddr=resultset.getString(4);
		    	
		    	System.out.println(sid+"\t"+sname+"\t"+sage+"\t"+saddr);
		    }
		  
		} catch (ClassNotFoundException ce) {
			// TODO Auto-generated catch block
			ce.printStackTrace();
		}
		catch (SQLException se) {
			// TODO Auto-generated catch block
			se.printStackTrace();
		}
		catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally {
			if(connection!=null) {
				try {
					connection.close();
					System.out.println("Connection Closed....");
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}
		

	}

}
