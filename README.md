# TODO program for homework 1 for LeverX online course
### Author Lizaveta Ivanouskaya

### Description
A simple Java project demonstrating the use of packages and organized class structure.
Local and anonymous classes added according to the task.
Nested, local and anonymous classes marked with comments.

### Compile instruction
1. Go to the 'TaskManager' project directory.
2. Compile program.
   ```bash
   mvn compile
3. Start program:
    ```bash
   mvn exec:java -Dexec.mainClass="leverx.homework.Main"

### Create executable JAR file
1. Go to the 'TaskManager' folder
2. Create JAR file with the command below. It will be created in "TaskManager\target\TaskManager-1.0-SNAPSHOT.jar"
   ```bash
   mvn clean package
3. Run JAR file:
   ```bash
   mvn exec:java -Dexec.mainClass="leverx.homework.Main"

