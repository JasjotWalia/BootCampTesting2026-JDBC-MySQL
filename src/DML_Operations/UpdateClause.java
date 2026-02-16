package DML_Operations;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class UpdateClause {

	public static void main(String[] args) throws SQLException {
		Connection conn = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/seleniumtestdata", "root",
				"Cfg@12345678");
		Statement st = conn.createStatement();
		String s = "update book_detl set author='Raghavendra' where author='Newton'";

		int res = st.executeUpdate(s);

		if (res > 0) {
			System.out.println("Query executed: Value changed successfully! Rows updated: " + res);
		} else {
			System.out.println("No rows updated. Either no records matched the WHERE condition or data is unchanged.");
		}

		conn.close();

	}

}
