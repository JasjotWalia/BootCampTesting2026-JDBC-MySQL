package DML_Operations;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ConcatStrings {

	public static void main(String[] args) throws SQLException {
		Connection conn = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/seleniumtestdata", "root",
				"Cfg@12345678");
		Statement st = conn.createStatement();
		String s = "select concat(ename,' is working as ',job) 'employee and his' from emp";
		ResultSet rs = st.executeQuery(s);
		while (rs.next()) {
		    System.out.println(rs.getString(1));
		}
		/*
		 * String[] depts = {"10","20","30"};
		 * 
		 * for (String d : depts) { String q =
		 * "select concat(ename,' ',job) from emp where deptno=" + d; ResultSet rs =
		 * st.executeQuery(q);
		 * 
		 * System.out.println("+=+=+ Dept " + d + " +=+=+"); while (rs.next()) {
		 * System.out.println(rs.getString(1)); } System.out.println("\n"); }
		 */
		conn.close();
	}

}
