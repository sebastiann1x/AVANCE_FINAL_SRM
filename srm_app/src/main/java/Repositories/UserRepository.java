package Repositories;

import Models.User;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserRepository {
    private Connection conn;


    public UserRepository( Connection conn ) {
        this.conn = conn;
    }

    public void saveUser(User user) throws SQLException {
    // Determinar la consulta SQL según si el usuario ya existe (id > 0) o es nuevo
    String sql = (user.getId() != null && user.getId() > 0)
            ? "UPDATE users SET national_id = ?, name = ?, pin = ? WHERE id = ?"
            : "INSERT INTO users (national_id, name, pin) VALUES (?, ?, ?)";

    try (PreparedStatement preparedStatement = conn.prepareStatement(sql)) {
        if (user.getId() != null && user.getId() > 0) {
            // Parámetros para actualización
            preparedStatement.setString(1, user.getNationalId());
            preparedStatement.setString(2, user.getName());
            preparedStatement.setString(3, user.getPin());
            preparedStatement.setLong(4, user.getId());
        } else {
            // Parámetros para inserción
            preparedStatement.setString(1, user.getNationalId());
            preparedStatement.setString(2, user.getName());
            preparedStatement.setString(3, user.getPin());
        }

        // Ejecutar la consulta
        preparedStatement.executeUpdate();
    }
}

    public User getUserById(Long userId) throws SQLException {

        String sql = "SELECT * FROM users WHERE id = ?";

        try(PreparedStatement preparedStatement = conn.prepareStatement(sql)) {
            preparedStatement.setLong(1, userId);

            try(ResultSet rs = preparedStatement.executeQuery()){
                return createUser(rs);
            }
        }
    }

    public User getUserByUser(String userName) throws SQLException {
        String sql = "SELECT * FROM users WHERE name = ?";
        try(PreparedStatement preparedStatement = conn.prepareStatement(sql)) {
            preparedStatement.setString(1, userName);
            try(ResultSet rs = preparedStatement.executeQuery()){
                if(rs.next()) {
                    return createUser(rs);
                }
            }
        }
        return null;
        
    }



    private User createUser(ResultSet rs) throws SQLException {
        User user = new User();
        user.setId(rs.getLong("id"));
        user.setName(rs.getString("name"));
        user.setNationalId(rs.getString("national_id"));
        user.setPin(rs.getString("pin"));
        System.out.println(user);
        return user;
    }
}

