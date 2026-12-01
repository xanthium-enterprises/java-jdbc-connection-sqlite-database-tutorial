// JavaSqliteDbConnect.java
// Java Code to Create and Connect to a SQLite Database on Disk
// No data is written to the database,just creation 
// (c) 2026 www.xanthium.in

// Make sure that SQLite JDBC Driver (.jar) is in the same directory as the .java file 

// Run the code after compiling
// java -classpath ".;sqlite-jdbc-3.51.2.0.jar" JavaSqliteDbConnect   # in Windows
// java -classpath ".:sqlite-jdbc-3.51.2.0.jar" JavaSqliteDbConnect   # in macOS or Linux

// For No Warnings 
// java --enable-native-access=ALL-UNNAMED -classpath ".;sqlite-jdbc-3.51.2.0.jar" JavaSqliteDbConnect


import java.sql.*;

public class JavaSqliteDbConnect
{
	public static void main(String[] args)
	{
		String SqliteDbUrl = "jdbc:sqlite:TestDatabase.db";

		try(Connection sqlite_conn = DriverManager.getConnection(SqliteDbUrl))
		{
			System.out.println("Connected to SQLite database!");
			System.out.println("Is the Connection to the Database Closed =  " + sqlite_conn.isClosed());
		}
		catch (Exception e) 
		{
            System.out.println(e.getMessage());
        }

        
	}
}