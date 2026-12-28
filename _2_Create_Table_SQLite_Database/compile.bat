DEL *.class
javac JavaSqliteDbCreateTablePstatement.java
java --enable-native-access=ALL-UNNAMED -classpath ".;sqlite-jdbc-3.51.2.0.jar" JavaSqliteDbCreateTablePstatement
PAUSE