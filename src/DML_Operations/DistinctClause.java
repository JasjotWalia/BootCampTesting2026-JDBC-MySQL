package DML_Operations;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class DistinctClause {
	static final String DB_URL = "jdbc:mysql://127.0.0.1:3306/SeleniumTestdata";
	static final String USER = "root";
	static final String PASSWORD = "Cfg@12345678";
	static final String QUERY = "SELECT distinct(job) FROM emp";

	public static void main(String[] args) {

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASSWORD);
					Statement st = conn.createStatement();
					ResultSet rs = st.executeQuery(QUERY);) {

				while (rs.next()) {
					System.out.println("Job: " + rs.getString("job"));
					System.out.println("+=+=+=+=+=+=+=+=+=+=+=+");
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
