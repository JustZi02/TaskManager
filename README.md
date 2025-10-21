# TODO program for homework 1 for LeverX online course
### Author Lizaveta Ivanouskaya

### Description
A simple Java project demonstrating the use of packages and organized class structure.

### Compile instruction
1. Go to the root directory where package 'src/main/java' is located.
2. Fill your 'out' file and compile program
   ```bash
   javac -d out leverx\homework\utility\*.java leverx\homework\data\*.java leverx\homework\ui\*.java leverx\homework\service\*.java leverx\homework\model\*.java leverx\homework\Main.java
3. Start program:
    ```bash
   java -cp out leverx.homework.Main

### Create executable JAR file
1. Go to the 'src/main/java' folder
2. Create JAR file:
   ```bash
   jar cfe Homework1.jar leverx.homework.Main -C out .
3. Run JAR file:
   ```bash
   java -jar Homework1.jar
   

