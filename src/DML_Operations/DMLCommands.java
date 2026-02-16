package DML_Operations;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DMLCommands {

	public static void main(String[] args) throws SQLException {
		Connection conn = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/automation_testing", "root",
				"Cfg@12345678");
		Statement st = conn.createStatement();
		System.out.println("Insert query in progress");
		st.executeUpdate("insert into emp_detl values ('Amit', 'Sharma', 'amit.sharma1@example.com', 87654321, 'Coforge')");
		st.executeUpdate("insert into emp_detl values ('Riya', 'Verma', 'riya.verma1@example.com', 74561234, 'TCS')");
		st.executeUpdate("insert into emp_detl values ('Karan', 'Singh', 'karan.singh1@example.com', 98761234, 'Infosys')");
		st.executeUpdate("insert into emp_detl values ('Simran', 'Kaur', 'simran.kaur1@example.com', 81234567, 'Accenture')");
		st.executeUpdate("insert into emp_detl values ('Vikram', 'Mehta', 'vikram.mehta1@example.com', 92345678, 'Wipro')");
		System.out.println("Rows inserted");
		String s = "select * from emp_detl";
		ResultSet rs = st.executeQuery(s);
		System.out.println("=========== emp_detl (All Rows) ===========");
		while (rs.next()) {
			System.out.println("First Name : " + rs.getString("first_name"));
			System.out.println("Last Name  : " + rs.getString("last_name"));
			System.out.println("Email      : " + rs.getString("email_id"));
			System.out.println("Mobile No. : " + rs.getInt("mobile_no"));
			System.out.println("Company    : " + rs.getString("company"));
			System.out.println("+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+");
		}
		rs.close();
		st.close();
		conn.close();
	}

}
