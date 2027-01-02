DEL *.class
javac  -Xdiags:verbose JavaSqliteUpdateDataRecords.java
java --enable-native-access=ALL-UNNAMED -classpath ".;sqlite-jdbc-3.51.2.0.jar" JavaSqliteUpdateDataRecords
PAUSE