package lotto;

import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.*;
import java.util.Properties;

final class LottoDatabase {
    static void save(Draw draw, String numbers) throws SQLException {
        Properties login = new Properties();
        try (Reader input = Files.newBufferedReader(Path.of("mysql-local.properties"))) {
            login.load(input);
        } catch (IOException error) {
            throw new SQLException("Set the MySQL login in mysql-local.properties.", error);
        }
        try (Connection db = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/lotto_db", login);
             PreparedStatement insert = db.prepareStatement("""
                 INSERT INTO lotto_results (minimum_number, maximum_number, quantity, generated_numbers)
                 VALUES (?, ?, ?, ?)
                 """)) {
            insert.setInt(1, draw.minimum());
            insert.setInt(2, draw.maximum());
            insert.setInt(3, draw.quantity());
            insert.setString(4, numbers);
            if (insert.executeUpdate() != 1) throw new SQLException("Expected one saved draw.");
        }
    }
}
