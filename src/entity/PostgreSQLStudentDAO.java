package entity;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

public class PostgreSQLStudentDAO implements StudentDAO {
	

	@Override
	public void create(List<Student> list) throws ClassNotFoundException,SQLException {
		Class.forName("org.postgresql.Driver");
		String url="jdbc:postgresql://localhost:5432/TestDb";
		String username="postgres";
		String password="DibyadarshiMaity@2004";
		
		Connection connection = DriverManager.getConnection(url, username,password);
		Statement statement = connection.createStatement();
		String query="Create Table Student(id INT PRIMARY KEY,name VARCHAR(35),email TEXT UNIQUE,age INT,mobileno VARCHAR(10) UNIQUE); ";
		boolean executed=statement.execute(query);
		if(!executed)
		{
			System.out.println(statement.getUpdateCount());
		}
		System.out.println("Table created successfull");
		String query2="insert into Student values(?,?,?,?,?);";
		PreparedStatement statement2 = connection.prepareStatement(query2);
		for(Student obj:list)
		{
		statement2.setInt(1,obj.id);
		statement2.setString(2,obj.name);
		statement2.setString(3,obj.email);
		statement2.setInt(4,obj.age);
		statement2.setString(5,obj.mobile);
		int t=statement2.executeUpdate();
		System.out.println("Rows Inserted successful:"+t);
		}
		connection.close();
		System.out.println("value added successfully");	
	}

	@Override
	public void read(int id) throws ClassNotFoundException,SQLException{
		Class.forName("org.postgresql.Driver");
		String url="jdbc:postgresql://localhost:5432/TestDb";
		String username="postgres";
		String password="DibyadarshiMaity@2004";
		
		Connection connection = DriverManager.getConnection(url, username,password);
		
		Statement statement = connection.createStatement();
		
		String query="Select * from Student where id="+id+";";
		
		ResultSet result=statement.executeQuery(query);
		    while(result.next())
		    {
		    	System.out.println(result.getInt(1)+" "+result.getString(2)+" "+result.getString(3)+" "+result.getInt(4)+" "+result.getString(5));
		    }
		connection.close();
	
	}

	@Override
	public void update(String s,String mobileno) throws ClassNotFoundException,SQLException{
		Class.forName("org.postgresql.Driver");
		String url="jdbc:postgresql://localhost:5432/TestDb"; 
		String username="postgres";
		String password="DibyadarshiMaity@2004";
		
		Connection connection = DriverManager.getConnection(url, username,password);
		
		String query="update into student set email=? where mobileno=?";
		PreparedStatement statement = connection.prepareStatement(query);
		statement.setString(1,s);
		statement.setString(2,mobileno);
	
	}

	@Override
	public void delete(int id) throws ClassNotFoundException,SQLException{
		Class.forName("org.postgresql.Driver");
		String url="jdbc:postgresql://localhost:5432/TestDb"; 
		String username="postgres";
		String password="DibyadarshiMaity@2004";
		
		Connection connection = DriverManager.getConnection(url, username,password);
		
		Statement statement = connection.createStatement();
		String query="Delete from student where id="+id+";";
		
		int n=statement.executeUpdate(query);
		System.out.println("Rows affected "+ n);
		connection.close();
		System.out.println("deleted successfully");

	}

}
