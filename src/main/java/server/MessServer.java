package server;

import database.DBConnection;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Properties;

public class MessServer {
	public static void main(String[] args) {
		int port = 5000;
		try {
			// Ensure DB is reachable on startup
			Connection c = DBConnection.getConnection();
			if (c == null) {
				throw new IllegalStateException("Database connection is null");
			}
			Properties p = new Properties();
			p.load(DBConnection.class.getClassLoader().getResourceAsStream("config.properties"));
			String portStr = p.getProperty("server.port");
			if (portStr != null) {
				port = Integer.parseInt(portStr.trim());
			}
		} catch (SQLException | IOException e) {
			throw new RuntimeException("Failed to initialize server", e);
		}

		try (ServerSocket serverSocket = new ServerSocket(port)) {
			System.out.println("Server started on port " + port + ". Waiting for clients...");
			while (true) {
				Socket socket = serverSocket.accept();
				new Thread(new RequestHandler(socket)).start();
			}
		} catch (IOException e) {
			throw new RuntimeException("Server error", e);
		}
	}
}

