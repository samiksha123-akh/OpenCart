package utilities;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class fileUtility {

		public String getDataFromPropertiesFile(String key) throws IOException
		{
		
			FileInputStream fis= new FileInputStream("./config.properties");
			Properties prop=new Properties();
			prop.load(fis);
			String data=prop.getProperty(key);	
			return data;
		}

	}


