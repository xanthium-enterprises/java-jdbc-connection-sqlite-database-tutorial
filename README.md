# Java JDBC Connection to Sqlite3 Database CRUD Operation Tutorial
![Java JDBC Connection to Sqlite3 Database CRUD Operation Tutorial](Images/jdbc-block-diagram-2.png)
In this beginner friendly tutorial ,you will learn how to connect with an SQLite Database from Java Language using the xerial SQLite JDBC driver and perform basic CRUD operations like 
- How to create a java jdbc connection url string to communicate with SQLite database
- How to create a connection object to SQLite Database from Java Language
- Creating a Table inside a SQLite Database using Java Language
- Reading a Row from your SQLite Database using Java and displaying on Command line
- Updating a column in your SQLite Database using Java JDBC API
- Deleting data from your SQLite Database using Java JDBC API
- How to create Java JDBC database Connection URL String for SQLite

Here we will be using the [SQLite JDBC driver from xerial](https://github.com/xerial/sqlite-jdbc) 

- The whole tutorial will be done using command line and JDK 
- A Practice SQLite Database is also included in the Repo

- ![](Images/compiling-java-sqlite-jdbc-windows11.jpg)
- ![](Images/reading-data-from-sqlite-db-using-java.png)
Here we will also explain the major classes/interfaces in the Java JDBC API  and the their corresponding methods used for interacting with the SQLite Database in detail.

## Online Tutorial Website 
you can find the Complete JDBC Java SQLite Database programming Tutorial along with Youtube video using the below links

- [Complete Java JDBC SQLite Database Connection Tutorial for Beginners](https://www.xanthium.in/cross-platform-java-jdbc-sqlite-database-driver-connector-tutorial)
- [Youtube link to Complete JDBC Java SQLite Database programming Tutorial]()

## Tutorial Overview
In this tutorial, we will learn how to create and connect to an SQLite database using the Java programming language and perform CRUD (Create, Read, Update, and Delete) operations using the Java JDBC API.

We will explore the various classes and interfaces provided by the Java JDBC API and learn how to establish a connection to an SQLite database stored locally on your file system using the Xerial SQLite JDBC Driver.

Starting with database creation and connectivity, we will gradually explore how to create database tables, insert records, retrieve stored data, update existing records, and delete records from an SQLite database using Java.

We will also learn how to integrate the SQLite JDBC driver into our Java application at runtime and handle database-related exceptions (SQLException) to make our applications more reliable and robust.

Throughout this tutorial, we will cover the following topics:
- Creating and Connecting to an SQLite Database Using Java
- Creating Tables Inside an SQLite Database Using Java
- Creating Tables Using the JDBC Statement Interface
- Creating Tables Using the JDBC PreparedStatement Interface
- Inserting Records into an SQLite Database Using Java
- Reading Records from an SQLite Database Using Java
- Understanding the JDBC ResultSet Interface
- Understanding the ResultSet Cursor Position
- Updating Records in an SQLite Database Using Java
- Deleting Records from an SQLite Database Using Java
- Handling SQL Exceptions (SQLException) in Java
- Differences between execute(),executeQuery() & executeUpdate() methods of the JDBC and when to use it.

## JDBC Java Classes,interfaces Methods covered
Here we will be learning about the following classes interfaces and methods provided by the JDBC
- **DriverManager Class**
  - Manages JDBC database drivers and provides methods to establish connections to databases.
  - ![DriverManager Class](Images/jdbc-connection-classes-mind-map.png)
- **Connection Interface**
  - Represents an active connection between a Java application and a database.
  - ![Connection Interface](Images/jdbc-connection-object-mm.png)
- **Statement	Interface**
  - Used to execute static SQL statements such as CREATE, INSERT, UPDATE, and DELETE.
- **PreparedStatement	Interface**
  - Used to execute parameterized SQL statements. It helps prevent SQL injection and makes it easier to execute queries with dynamic values.
  -  ![PreparedStatement Interface](Images/preparedstement-methods-mindmap.jpg)
- **ResultSet Interface**
  - Represents the tabular data returned by a SQL SELECT query and provides methods to retrieve individual column values.
  -  ![Connection Interface](Images/resultset-interface-2.jpg)
- **SQLException Class**
  - An exception class used to handle database-related errors that occur during JDBC operations.

## Compilers and Software Tools 
- [Download Java JDK from Oracle's Website](https://www.oracle.com/in/java/technologies/downloads/) for compiling and running Java Files
- [Download SQLite JDBC driver from xerial](https://github.com/xerial/sqlite-jdbc)
- [Download DB Browser for Database Visualization](https://sqlitebrowser.org/dl/)
- [Freeplane](https://en.wikipedia.org/wiki/Freeplane) is a free, open source software application for creating mind maps (diagrams of connections between ideas), and electronic outlines.

## Free Practice SQLite Database
![Free Practice SQLite Database](/Images/testdb.png)

## SQL Query Gists used 
- [SQL Code for creating a table inside SQLite Database using Java JDBC API](https://gist.github.com/xanthium-enterprises/3a92236a82d9ec722074615c270a294b)
- [SQL Code for INSERT DATA INTO SQLite Database students](https://gist.github.com/xanthium-enterprises/3a92236a82d9ec722074615c270a294b)
- [SQL query to Read data from SQLite Database using Java JDBC API](https://gist.github.com/xanthium-enterprises/387ad18158a15c432670b4751dfbe147)
- [Updating Records in a SQLite Database Using Java JDBC API](https://gist.github.com/xanthium-enterprises/9addf68ad989070d49ebe8aa40cf35f5)

