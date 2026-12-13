package lotto;

import java.sql.*;

final class LottoDatabase {
    static final String URL = "jdbc:sqlite:lotto_db";
    static void save(Draw draw, String numbers) throws SQLException {
        try (Connection db = DriverManager.getConnection(URL);
             Statement schema = db.createStatement()) {
            schema.executeUpdate("""
                CREATE TABLE IF NOT EXISTS lotto_results (
                    run_id INTEGER PRIMARY KEY AUTOINCREMENT,
                    minimum_number INT NOT NULL,
                    maximum_number INT NOT NULL,
                    quantity INT NOT NULL,
                    generated_numbers VARCHAR(500) NOT NULL,
                    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL
                )
                """);
            try (PreparedStatement insert = db.prepareStatement("""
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
}

