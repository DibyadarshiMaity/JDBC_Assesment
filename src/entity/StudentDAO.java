package entity;
import java.sql.SQLException;
import java.util.List;

public interface StudentDAO {
	public void create(List<Student> list)throws ClassNotFoundException,SQLException;
	public void read(int id)throws ClassNotFoundException,SQLException;
	public void update(String s,String mobileno)throws ClassNotFoundException,SQLException;
	public void delete(int id)throws ClassNotFoundException,SQLException;
	

}
