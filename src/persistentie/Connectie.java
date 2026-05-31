package persistentie;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class Connectie {
	public static final String JDBC_URL;
	public static final String user;
	public static final String password;

	static {
		Properties props = new Properties();
		try {
			BufferedReader br = new BufferedReader(new FileReader("mysql.env"));
			props.load(br);
		} catch (IOException e) {
			throw new RuntimeException(e.getMessage());
		}
		JDBC_URL = props.getProperty("url");
		user = props.getProperty("username");
		password = props.getProperty("password");
	}
}