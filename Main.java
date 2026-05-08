package jm.task.core.jdbc;

import jm.task.core.jdbc.service.UserServiceImpl;

public class Main {
    public static void main(String[] args) {
        UserServiceImpl user = new UserServiceImpl();
        user.createUsersTable();
        user.saveUser("Сергей", "Гуссеин", (byte) 33);
        user.saveUser("Александр", "Спирит", (byte) 22);
        user.saveUser("Николай", "Петросян", (byte) 24);
        user.saveUser("Светлана", "Яковлева", (byte) 25);
        System.out.println(user.getAllUsers());
        user.cleanUsersTable();
        user.dropUsersTable();
    }
}
