package DML_Operations;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class OrderByClause {

	static final String DB_URL = "jdbc:mysql://127.0.0.1:3306/SeleniumTestdata";
	static final String USER = "root";
	static final String PASSWORD = "Cfg@12345678";

	public static void main(String[] args) {
		orderByEname();
		orderByJob();
		orderByEmpno();
		orderByMgr();
		orderBySal();
		orderByDeptno();
	}

	public static void orderByEname() {
		OrderBy("ename");
	}

	public static void orderByJob() {
		OrderBy("job");
	}

	public static void orderByEmpno() {
		OrderBy("empno");
	}

	public static void orderByMgr() {
		OrderBy("mgr");
	}

	public static void orderBySal() {
		OrderBy("sal");
	}

	public static void orderByDeptno() {
		OrderBy("deptno");
	}

	private static void OrderBy(String columnName) {
		String query = "SELECT * FROM emp ORDER BY " + columnName;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASSWORD);
					Statement st = conn.createStatement();
					ResultSet rs = st.executeQuery(query)) {

				System.out.println("==============================================");
				System.out.println("   EMP TABLE DATA ORDER BY: " + columnName);
				System.out.println("==============================================");
				while (rs.next()) {
					System.out.println("Emp No.: " + rs.getString("empno"));
					System.out.println("Emp Name: " + rs.getString("ename"));
					System.out.println("Job Role: " + rs.getString("job"));
					System.out.println("Reporting Manager: " + rs.getString("mgr"));
					System.out.println("Date of Hiring: " + rs.getString("hiredate"));
					System.out.println("Salary: " + rs.getString("sal"));
					System.out.println("Dept No.: " + rs.getString("deptno"));
					System.out.println("+=+=+=+=+=+=+=+=+=+=+=+");
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}