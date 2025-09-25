package com.test.property;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertyFileReader {
	static Properties pr;

	public PropertyFileReader() throws IOException {
		// TODO Auto-generated constructor stub
		File f = new File(".\\src\\main\\java\\com\\test\\property\\amazon.properties");
		FileInputStream fis = new FileInputStream(f);
		pr = new Properties();
		pr.load(fis);

	}

	public static String getBrowser() {
		// TODO Auto-generated method stub
		String property = pr.getProperty("browser");
		return property;
	}

}
