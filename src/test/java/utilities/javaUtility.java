package utilities;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;
public class javaUtility {

    // Generate Random Number
    public int getRandomNumber() {
        Random random = new Random();
        int num = random.nextInt(10000);
        return num;
    }

    // Generate Random String
    public String getRandomString() {
        String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
        StringBuilder sb = new StringBuilder();
        Random random = new Random();

        for (int i = 0; i < 8; i++) {
            int index = random.nextInt(characters.length());
            sb.append(characters.charAt(index));
        }

        return sb.toString();  
    }

public String currentDateTimeStamp() {

    SimpleDateFormat df = new SimpleDateFormat("yyyyMMdd_HHmmss_SSS");

    Date dt = new Date();

    String currentDateTimeStamp = df.format(dt);

    return currentDateTimeStamp;
}

}



