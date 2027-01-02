// JavaSqliteDeleteDataRecords.java
// Java Code to DELETE a Record from SQLite Database using Java JDBC API 
// (c) 2026 www.xanthium.in

// Make sure that SQLite JDBC Driver (.jar) is in the same directory as the .java file 

// Run the code after compiling
// java -classpath ".;sqlite-jdbc-3.51.2.0.jar" JavaSqliteDeleteDataRecords   # in Windows
// java -classpath ".:sqlite-jdbc-3.51.2.0.jar" JavaSqliteDeleteDataRecords   # in macOS or Linux

// For No Warnings 
// java --enable-native-access=ALL-UNNAMED -classpath ".;sqlite-jdbc-3.51.2.0.jar" JavaSqliteDeleteDataRecords 


import java.sql.*;

public class JavaSqliteDeleteDataRecords
{
	public static void main(String[] args)
	{
		String SqliteDbUrl = "jdbc:sqlite:TestDatabase.db"; //SQLite Connection String 

		// SQL query to DELETE a record from the SQLite Database
		
		String SQL_Query_DELETE_data = "DELETE FROM students WHERE id > ?"; //SQL query to delete record whose id higher than a specific number


		try(Connection sqlite_conn = DriverManager.getConnection(SqliteDbUrl)) //Connect with SQLite DB on Disk 
		{
			System.out.println("\n Connected to SQLite database fom Java");
			
			
			try(PreparedStatement pre_stmt = sqlite_conn.prepareStatement(SQL_Query_DELETE_data))
				{
					pre_stmt.setInt(1,5); // WHERE id > ? ,here id >5 
					
					pre_stmt.executeUpdate();

				}
			catch (SQLException e) 
				{
					System.out.println("\nException Occured during the PreparedStatement");
            		System.out.println(e.getMessage());
        		}

		}
		catch (SQLException e) 
		{
			System.out.println("\nException Occured during Connection ");
            System.out.println(e.getMessage());
        }

        
	}
}