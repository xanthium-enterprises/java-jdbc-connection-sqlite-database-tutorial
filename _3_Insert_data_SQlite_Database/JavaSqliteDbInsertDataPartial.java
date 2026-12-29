// JavaSqliteDbInsertDataPartial.java
// Java Code to INSERT some data into SQLite Database on Disk using JDBC API 
// (c) 2026 www.xanthium.in

// Make sure that SQLite JDBC Driver (.jar) is in the same directory as the .java file 

// Run the code after compiling
// java -classpath ".;sqlite-jdbc-3.51.2.0.jar" JavaSqliteDbInsertDataPartial   # in Windows
// java -classpath ".:sqlite-jdbc-3.51.2.0.jar" JavaSqliteDbInsertDataPartial   # in macOS or Linux

// For No Warnings 
// java --enable-native-access=ALL-UNNAMED -classpath ".;sqlite-jdbc-3.51.2.0.jar" JavaSqliteDbInsertDataPartial


import java.sql.*;

public class JavaSqliteDbInsertDataPartial
{
	public static void main(String[] args)
	{
		String SqliteDbUrl = "jdbc:sqlite:TestDatabase.db"; //SQLite Connection String 

		// SQL query to INSERT a Record into the database table
		// Triple quotes use to make sure that SQL query can span multiple lines

		String SQL_Query_Insert_Data_Record = """
		                                   INSERT INTO students (name,
                                                                 age,
                                                                 gender,
                                                                 date_of_birth
                                                                )
                                                                VALUES (?,?,?,?)
		                                """;


		try(Connection sqlite_conn = DriverManager.getConnection(SqliteDbUrl)) //Connect with SQLite DB on Disk 
		{
			System.out.println("Connected to SQLite database!");
			
			try(PreparedStatement pre_stmt = sqlite_conn.prepareStatement(SQL_Query_Insert_Data_Record ))
				{
					pre_stmt.setString(1,"Shreyas Talpade");                      // Insert name , String  
					pre_stmt.setInt(2,33);                                    // Insert age , Int
					pre_stmt.setString(3,"M");                                // Insert gender, String 
					pre_stmt.setString(4,"2001-04-15");                       // Insert date_of_birth , String ,Storing Date in ISO8601 will look like this YYYY-MM-DD
					

					int return_val = pre_stmt.executeUpdate(); //Update all Values

					System.out.println("Updated " + return_val + " rows");

				}
			catch (SQLException e) 
				{
					System.out.println("\nException Occured during the update");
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