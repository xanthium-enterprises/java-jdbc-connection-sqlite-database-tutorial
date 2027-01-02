// JavaSqliteUpdateDataRecords.java
// Java Code to Update data from SQLite Database on Disk using JDBC API 
// (c) 2026 www.xanthium.in

// Make sure that SQLite JDBC Driver (.jar) is in the same directory as the .java file 

// Run the code after compiling
// java -classpath ".;sqlite-jdbc-3.51.2.0.jar" JavaSqliteUpdateDataRecords   # in Windows
// java -classpath ".:sqlite-jdbc-3.51.2.0.jar" JavaSqliteUpdateDataRecords   # in macOS or Linux

// For No Warnings 
// java --enable-native-access=ALL-UNNAMED -classpath ".;sqlite-jdbc-3.51.2.0.jar" JavaSqliteUpdateDataRecords 


import java.sql.*;

public class JavaSqliteUpdateDataRecords
{
	public static void main(String[] args)
	{
		String SqliteDbUrl = "jdbc:sqlite:TestDatabase.db"; //SQLite Connection String 

		// SQL query to update age and name based on id.
		// Triple quotes use to make sure that SQL query can span multiple lines

		String SQL_Query_UPDATE_Data = """
		                                   UPDATE students 
		                                   SET age = ?,name = ? 
		                                   WHERE id = ?
		                               """ ;                    //SQL query to update age and name based on id.


		try(Connection sqlite_conn = DriverManager.getConnection(SqliteDbUrl)) //Connect with SQLite DB on Disk 
		{
			System.out.println("\n Connected to SQLite database fom Java");
			
			//Java Code to Update column of the SQLite DB based on a specific condition, here based on id.
			try(PreparedStatement pre_stmt = sqlite_conn.prepareStatement(SQL_Query_UPDATE_Data))
				{
					pre_stmt.setInt(1,100);            // SET age = ?
					pre_stmt.setString(2,"New Name");  // name = ? 
					pre_stmt.setInt(3,1);              // WHERE id = ?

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