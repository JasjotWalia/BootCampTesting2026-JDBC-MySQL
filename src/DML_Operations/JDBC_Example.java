package DML_Operations;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class JDBC_Example {

	static final String DB_URL = "jdbc:mysql://127.0.0.1:3306/SeleniumTestdata";
	static final String USER = "root";
	static final String PASSWORD = "Cfg@12345678";
	static final String QUERY = "SELECT * FROM book_detl";

	public static void main(String[] args) {

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASSWORD);
					Statement st = conn.createStatement();
					ResultSet rs = st.executeQuery(QUERY);) {

				while (rs.next()) {
					System.out.println("B.No.: " + rs.getString("book_no"));
					System.out.println("Title: " + rs.getString("title"));
					System.out.println("Sub Code: " + rs.getString("sub_code"));
					System.out.println("Author: " + rs.getString("author"));
					System.out.println("-------------------------");
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}