package projectBank;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class DBConnection {
	private static DBConnection instance;

	private Connection connection;
	private static String url;
	private static String userName;
	private static String password;
	
	private static final Logger logger = LogManager.getLogger("DBConnection");

	private DBConnection() {
		try {
			Properties prop = new Properties();
			try {
				prop.load(new FileInputStream("db.config"));
			} catch (Exception e) {
				logger.error(e.getMessage());
			}
			url = prop.getProperty("db.url");
			userName = prop.getProperty("db.username");
			password = prop.getProperty("db.password");
			connection = DriverManager.getConnection(url,userName,password);
		} catch (SQLException e) {
			logger.error(e.getMessage());
		}
	}

	public static DBConnection getInstance(){
		logger.info("DB Connection Instance Get");
			if (instance == null) {
				instance = new DBConnection();
			}
			return instance;
	}

	public Connection getConnection() {
		return connection;
	}
}
