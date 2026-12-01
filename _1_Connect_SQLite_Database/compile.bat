DEL *.class
javac JavaSqliteDbConnect.java
java --enable-native-access=ALL-UNNAMED -classpath ".;sqlite-jdbc-3.51.2.0.jar" JavaSqliteDbConnect
PAUSE