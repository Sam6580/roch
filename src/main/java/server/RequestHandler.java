package server;

import database.DBConnection;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class RequestHandler implements Runnable {
	private final Socket socket;

	public RequestHandler(Socket socket) {
		this.socket = socket;
	}

	@Override
	public void run() {
		try (ObjectInputStream ois = new ObjectInputStream(socket.getInputStream());
		     ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream())) {
			// Protocol V1: read student name string, return CSV "month:amount,month:amount,..."
			String studentName = (String) ois.readObject();
			Connection conn = DBConnection.getConnection();
			try (PreparedStatement stmt = conn.prepareStatement(
				"SELECT month, amount FROM mess_records WHERE student_name = ? ORDER BY id")) {
				stmt.setString(1, studentName);
				try (ResultSet rs = stmt.executeQuery()) {
					StringBuilder data = new StringBuilder();
					while (rs.next()) {
						if (data.length() > 0) data.append(',');
						data.append(rs.getString("month")).append(':').append(rs.getDouble("amount"));
					}
					oos.writeObject(data.toString());
				}
			}
		} catch (Exception e) {
			// In a real app, use logging; here we just print the stack trace
			e.printStackTrace();
		}
	}
}

