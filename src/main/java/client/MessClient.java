package client;

import database.DBConnection;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.Properties;

public class MessClient {
	public static String getBillData(String studentName) {
		int port = 5000;
		try {
			Properties p = new Properties();
			p.load(DBConnection.class.getClassLoader().getResourceAsStream("config.properties"));
			String portStr = p.getProperty("server.port");
			if (portStr != null) {
				port = Integer.parseInt(portStr.trim());
			}
		} catch (Exception ignored) {
			// use default port
		}

		try (Socket socket = new Socket("localhost", port);
		     ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream());
		     ObjectInputStream ois = new ObjectInputStream(socket.getInputStream())) {
			oos.writeObject(studentName);
			Object resp = ois.readObject();
			return resp == null ? "" : resp.toString();
		} catch (Exception e) {
			e.printStackTrace();
			return "";
		}
	}
}

