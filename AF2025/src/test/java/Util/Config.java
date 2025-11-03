package Util;

import java.io.FileInputStream;
import java.util.Properties;

public class Config {
	private static Properties p =new Properties();
	static {
	try {
		FileInputStream filestream =new FileInputStream("src/test/resources/config.properties");
		p.load(filestream);
	}catch(Exception e) {
		
	}
	}
	public static String prop(String s) {
		String s1=p.getProperty(s);
		return s1;
	}
	
	

}
