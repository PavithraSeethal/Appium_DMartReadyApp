package com.dmartready.utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class FileUtility {
	
		public String readDataFromPropertiesFile(String key) throws IOException {
			FileInputStream fis=new FileInputStream("./dmart_CommonData.properties");
			Properties p=new Properties();
			p.load(fis);
			String value = p.getProperty(key);
			return value;
			
		}

	}


