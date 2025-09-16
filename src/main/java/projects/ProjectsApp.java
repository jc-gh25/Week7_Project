package projects;

import java.sql.Connection;
import java.sql.SQLException;

import projects.dao.DbConnection;

public class ProjectsApp {

	public static void main(String[] args) {
		try {
            Connection conn = DbConnection.getConnection();
            if (conn != null) {
                System.out.println("Connection to database successful!");
                conn.close();
            }
        } catch (SQLException e) {
            System.err.println("Failed to connect to database: " + e.getMessage());
        }

	}

}
