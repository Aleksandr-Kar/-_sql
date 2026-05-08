package jm.task.core.jdbc.dao;

import jm.task.core.jdbc.model.User;
import jm.task.core.jdbc.service.UserService;
import jm.task.core.jdbc.util.Util;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDaoJDBCImpl implements UserDao {
    public UserDaoJDBCImpl() {

    }

        public void createUsersTable() {
            //строковой sql запрос
            String sql = "CREATE TABLE IF NOT EXISTS public.users (\n" +
                    "    id SERIAL PRIMARY KEY,\n" +
                    "    name VARCHAR(50),\n" +
                    "    lastName VARCHAR(50),\n" +
                    "    age SMALLINT" +
                    "); ";
            //создание соединение с БД  и создание обьекта  для SQL запроса
            try (Connection conn = Util.getConnection();
                 Statement stmt = conn.createStatement()) {
                //выполнение запроса
                stmt.execute(sql);
                System.out.println("Таблица users создана или уже существует");

            } catch (SQLException e) {
                throw new RuntimeException("Ошибка создания таблицы users", e);
            }

        }

    public void dropUsersTable() {
        String sql = "DROP TABLE IF EXISTS public.users CASCADE";

        //создание соединение с БД  и создание обьекта  для SQL запроса
        try (Connection conn = Util.getConnection();
             Statement stmt = conn.createStatement()) {
            //выполнение запроса
            stmt.execute(sql);
            System.out.println("Таблица users удалена или ее не было");

        } catch (SQLException e) {
            throw new RuntimeException("Ошибка удаления таблицы users", e);
        }
    }

    public void saveUser(String name, String lastName, byte age) {
        String sql = "INSERT INTO public.users (name, lastName, age) VALUES (?,?,?)";

        //создание соединение с БД  и создание обьекта  для SQL запроса
        try (Connection conn = Util.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            //выполнение запроса
            stmt.setString(1, name);
            stmt.setString(2, lastName);
            stmt.setInt(3, (int) age & 0xFF);
            int rowsAffected = stmt.executeUpdate();
            System.out.println("User с именем – " + name + " добавлен в базу данных ");
            System.out.println("Добавлено строк " + rowsAffected);

        } catch (SQLException e) {
            throw new RuntimeException("Ошибка добавления в таблицу users", e);
        }
    }

    public void removeUserById(long id) {
        String sql = "DELETE FROM public.users WHERE id = ?";

        try (Connection conn = Util.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            //выполнение запроса
            stmt.setLong(1, id);
            int rowsAffected = stmt.executeUpdate();
            System.out.println("Удалено строк " + rowsAffected);

        } catch (SQLException e) {
            throw new RuntimeException("Ошибка удаление строки в таблице users", e);
        }
    }

    public List<User> getAllUsers() {

        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM public.users";

        //создание соединение с БД  и создание обьекта  для SQL запроса
        try (Connection conn = Util.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            //выполнение запроса
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                User user = new User();
                user.setId(rs.getLong("id"));
                user.setName(rs.getString("name"));
                user.setLastName(rs.getString("lastName"));
                user.setAge(rs.getByte("age"));
                users.add(user);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Ошибка удаление строки в таблице users", e);
        }
        return users;
    }

    public void cleanUsersTable() {

        String sql = "TRUNCATE TABLE public.users";

        //создание соединение с БД  и создание обьекта  для SQL запроса
        try (Connection conn = Util.getConnection();
             Statement stmt = conn.createStatement()) {

            //выполнение запроса
            int rowsAffected = stmt.executeUpdate(sql);
            System.out.println("Таблица очищена удалено строк " + rowsAffected);


        } catch (SQLException e) {
            throw new RuntimeException("Ошибка удаление строки в таблице users", e);
        }
    }
}
