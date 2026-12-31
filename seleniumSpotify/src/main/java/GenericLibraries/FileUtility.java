package GenericLibraries;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class FileUtility
{
	public String readDataFromPropertiesFi;

	public String readDataFromPropertiesFile(String key)throws IOException{

		FileInputStream fis = new FileInputStream("/seleniumSpotify/src/test/resources/config.properties");

		Properties pobj = new Properties();

		pobj.load(fis);

		String value = pobj.getProperty(key);

		return value;
	}

}
