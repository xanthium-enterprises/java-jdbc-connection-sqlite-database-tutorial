DEL *.class
javac  -Xdiags:verbose JavaSqliteReadDataRecords.java
java --enable-native-access=ALL-UNNAMED -classpath ".;sqlite-jdbc-3.51.2.0.jar" JavaSqliteReadDataRecords
PAUSE