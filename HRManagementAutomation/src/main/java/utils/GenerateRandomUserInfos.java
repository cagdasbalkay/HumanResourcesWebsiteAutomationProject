package utils;

import java.util.Random;

public class GenerateRandomUserInfos {
	
	public static String generateRandomUserInfo(String prefix) {
	    String letters = "abcdefghijklmnopqrstuvwxyz";
	    StringBuilder name = new StringBuilder(prefix + "_");
	    Random random = new Random();

	    // 6 harf ekle
	    for (int i = 0; i < 6; i++) {
	        name.append(letters.charAt(random.nextInt(letters.length())));
	    }

	    // 0-999 arası sayı ekle
	    name.append(random.nextInt(1000));

	    return name.toString();
	}

}
