// JavaSqliteReadDataRecords.java
// Java Code to Read data from SQLite Database on Disk using JDBC API 
// (c) 2026 www.xanthium.in

// Make sure that SQLite JDBC Driver (.jar) is in the same directory as the .java file 

// Run the code after compiling
// java -classpath ".;sqlite-jdbc-3.51.2.0.jar" JavaSqliteReadDataRecords   # in Windows
// java -classpath ".:sqlite-jdbc-3.51.2.0.jar" JavaSqliteReadDataRecords   # in macOS or Linux

// For No Warnings 
// java --enable-native-access=ALL-UNNAMED -classpath ".;sqlite-jdbc-3.51.2.0.jar" JavaSqliteReadDataRecords 


import java.sql.*;

public class JavaSqliteReadDataRecords
{
	public static void main(String[] args)
	{
		String SqliteDbUrl = "jdbc:sqlite:TestDatabase.db"; //SQLite Connection String 

		// SQL query to INSERT a Record into the database table
		// Triple quotes use to make sure that SQL query can span multiple lines

		String SQL_Query_Read_Data = "SELECT * FROM students"; //SQL query to Select every thing from student table ,50 Records 


		try(Connection sqlite_conn = DriverManager.getConnection(SqliteDbUrl)) //Connect with SQLite DB on Disk 
		{
			System.out.println("\n Connected to SQLite database fom Java");
			
			try(PreparedStatement pre_stmt = sqlite_conn.prepareStatement(SQL_Query_Read_Data))
				{
					System.out.println("\n Reading from SQLite database using Java JDBC API ");
					System.out.println("=======================================================================\n");
					try(ResultSet rs = pre_stmt.executeQuery())
					{

						while(rs.next())
						{
							int id        = rs.getInt("id");
							String name   = rs.getString("name");
							int age       = rs.getInt("age");
							String gender = rs.getString("gender");
							String dob    = rs.getString("date_of_birth");
							String email  = rs.getString("email");
							String phone  = rs.getString("phone");
							Double marks  = rs.getDouble("marks_total");


							System.out.println(" " + id + " " + name + " " + age + " " + gender + " " + dob + " " + email  + " " + phone + " " + marks);
						}
					}
					catch (SQLException e) 
					{
						System.out.println("\nException Occured during the ResultSet Operation");
            			System.out.println(e.getMessage());
					}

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