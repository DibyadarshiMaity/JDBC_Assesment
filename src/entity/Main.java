package entity;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class Main {
public static void main(String[] args)throws InvalidStudentDataException, ClassNotFoundException, SQLException {
	List<Student> list=new ArrayList<>();
	Scanner sc=new Scanner (System.in);
	PostgreSQLStudentDAO ob=new PostgreSQLStudentDAO();
	while(true)
	{
	System.out.println("The menu is\n 1.create\n2.update\n3.read\n4.Delete\n5.Exit");
	int n=sc.nextInt();
	switch(n)
	{
	case 1:
	{
		System.out.println("Enter the number of records you want to enter");
		int n1=sc.nextInt();
		for(int i=1;i<=n1;i++)
		{ 
			
			System.out.println("Enter id ");
			int id=sc.nextInt();
			sc.nextLine();
			System.out.println("Enter name ");
			String name=sc.nextLine();
			System.out.println("Enter email ");
			String email=sc.nextLine();
			System.out.println("Enter age");
			int age=sc.nextInt();
			sc.nextLine();
			System.out.println("Enter mobileno");
			String mob=sc.nextLine();
			if(name==""||email.indexOf('@')==-1||age<0||mob.length()!=10)
			{
				throw new InvalidStudentDataException("Invalid data provided");
			}
			else
			{
				list.add(new Student(id,name,email,age,mob));
			}
		}
		ob.create(list);
		
	}
	break;
	case 2:
	{
		System.out.println("Enter email ");
		String email=sc.nextLine();
		System.out.println("Enter mobileno");
		String mob=sc.nextLine();
		ob.update(email, mob);

	}
	break;
	case 3:
	{
		System.out.println("Enter id ");
		int id=sc.nextInt();
		ob.read(id);
		
	}
	break;
	case 4:
	{
		System.out.println("Enter id ");
		int id=sc.nextInt();
		ob.delete(id);
	}
	break;
	case 5:
	{
		System.exit(0);
	}
	break;
	default:
	{
		System.out.println("Wrong choice");
	}
	}
	
}
}
}
