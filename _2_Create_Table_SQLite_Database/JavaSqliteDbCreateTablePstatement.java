// JavaSqliteDbCreateTablePstatement.java
// Java Code to Create and Connect to a SQLite Database on Disk using PreparedStatement object
// (c) 2026 www.xanthium.in

// Make sure that SQLite JDBC Driver (.jar) is in the same directory as the .java file 

// Run the code after compiling
// java -classpath ".;sqlite-jdbc-3.51.2.0.jar" JavaSqliteDbCreateTablePstatement   # in Windows
// java -classpath ".:sqlite-jdbc-3.51.2.0.jar" JavaSqliteDbCreateTablePstatement   # in macOS or Linux

// For No Warnings 
// java --enable-native-access=ALL-UNNAMED -classpath ".;sqlite-jdbc-3.51.2.0.jar" JavaSqliteDbCreateTablePstatement


import java.sql.*;

public class JavaSqliteDbCreateTablePstatement
{
	public static void main(String[] args)
	{
		String SqliteDbUrl = "jdbc:sqlite:TestDatabase.db"; //SQLite Connection String 

		// SQL query to create a Table stored in a String 
		// Triple quotes use to make sure that SQL query can span multiple lines

		String SQL_Query_Create_Table = """
		                                    CREATE TABLE IF NOT EXISTS students (
                                                                                  id INTEGER PRIMARY KEY AUTOINCREMENT,
                                                                                  name   TEXT  NOT NULL,
                                                                                  age    INTEGER,
                                                                                  gender TEXT CHECK(gender IN ('M','F','O')),
                                                                                  date_of_birth TEXT,
                                                                                  email  TEXT UNIQUE,
                                                                                  phone  TEXT,
                                                                                  course TEXT,
                                                                                  marks_total REAL CHECK(marks_total BETWEEN 0 AND 600),
                                                                                  address TEXT,
                                                                                  created_at TEXT DEFAULT CURRENT_TIMESTAMP
                                                                                ) STRICT;
		                                """;


		try(Connection sqlite_conn = DriverManager.getConnection(SqliteDbUrl)) //Connect with SQLite DB on Disk 
		{
			System.out.println("Connected to SQLite database!");
			
			PreparedStatement pre_stmt = sqlite_conn.prepareStatement(SQL_Query_Create_Table); //create a PreparedStatement object to execute the SQL query   

			pre_stmt.execute(); //Execute the SQL query using .execute() method 

			System.out.println("Table created Successfully ");
		}
		catch (SQLException e) 
		{
			System.out.println("\nException Occured");
            System.out.println(e.getMessage());
        }

        
	}
}