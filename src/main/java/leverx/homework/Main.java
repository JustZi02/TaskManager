package leverx.homework;

import leverx.homework.data.TaskInitializer;
import leverx.homework.service.TaskManager;
import leverx.homework.ui.TaskMenu;

public class Main {
    public static void main(String[] args) {

        System.out.println("Homework 1 from Liz");
        TaskInitializer.initialize();
        TaskMenu menu = new TaskMenu();
        menu.start();
    }
}