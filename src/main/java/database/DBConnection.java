package database;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBConnection {
	private static volatile Connection connection;
	private static volatile Properties properties;

	private DBConnection() {}

	private static Properties loadProperties() {
		if (properties == null) {
			synchronized (DBConnection.class) {
				if (properties == null) {
					try (InputStream in = DBConnection.class.getClassLoader().getResourceAsStream("config.properties")) {
						Properties p = new Properties();
						if (in != null) {
							p.load(in);
						}
						properties = p;
					} catch (Exception e) {
						throw new RuntimeException("Failed to load config.properties", e);
					}
				}
			}
		}
		return properties;
	}

	public static Connection getConnection() throws SQLException {
		if (connection == null || connection.isClosed()) {
			synchronized (DBConnection.class) {
				if (connection == null || connection.isClosed()) {
					Properties p = loadProperties();
					String url = p.getProperty("db.url");
					String user = p.getProperty("db.user");
					String pass = p.getProperty("db.password");
					connection = DriverManager.getConnection(url, user, pass);
				}
			}
		}
		return connection;
	}
}

