package util;

import java.io.FileInputStream;
import java.util.Properties;

import constants.FrameworkConstants;

public class ConfigReader {

	private static Properties prop;
	
	static {
		try {
			FileInputStream fis = new FileInputStream(FrameworkConstants.CONFIG_PATH);
			prop = new Properties();
			prop.load(fis);
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
	
	public static String getValue(String key) {
		return prop.getProperty(key);
	}
}
