// JavaSqliteDbInsertData.java
// Java Code to INSERT data into SQLite Database on Disk using JDBC API 
// (c) 2026 www.xanthium.in

// Make sure that SQLite JDBC Driver (.jar) is in the same directory as the .java file 

// Run the code after compiling
// java -classpath ".;sqlite-jdbc-3.51.2.0.jar" JavaSqliteDbInsertData   # in Windows
// java -classpath ".:sqlite-jdbc-3.51.2.0.jar" JavaSqliteDbInsertData   # in macOS or Linux

// For No Warnings 
// java --enable-native-access=ALL-UNNAMED -classpath ".;sqlite-jdbc-3.51.2.0.jar" JavaSqliteDbInsertData


import java.sql.*;

public class JavaSqliteDbInsertData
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
                                                                 date_of_birth,
                                                                 email,
                                                                 phone,
                                                                 course,
                                                                 marks_total, 
                                                                 address
                                                                ) 
                                            VALUES (?,?,?,?,?,?,?,?,?)
		                                """;


		try(Connection sqlite_conn = DriverManager.getConnection(SqliteDbUrl)) //Connect with SQLite DB on Disk 
		{
			System.out.println("Connected to SQLite database!");
			
			try(PreparedStatement pre_stmt = sqlite_conn.prepareStatement(SQL_Query_Insert_Data_Record ))
				{
					pre_stmt.setString(1,"Priya Reddy");                      // Insert name , String  
					pre_stmt.setInt(2,23);                                    // Insert age , Int
					pre_stmt.setString(3,"F");                                // Insert gender, String 
					pre_stmt.setString(4,"2005-04-15");                       // Insert date_of_birth , String ,Storing Date in ISO8601 will look like this YYYY-MM-DD
					pre_stmt.setString(5,"priyareddy@gmail.com");             // Insert email , String  
					pre_stmt.setString(6,"9876543210");                       // Insert phone  ,String 
					pre_stmt.setString(7,"Computer Science");                 // Insert course ,String
					pre_stmt.setDouble(8,525.50);                             // Insert marks_total,float
					pre_stmt.setString(9,"25, MG Road, Bengaluru, Karnataka");// Insert address ,String 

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