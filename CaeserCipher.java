/*
Author: Aqeel Mohamamd
Project: Caeser Encryption in Java
Date: 4/30/2025
*/
import java.util.Scanner;

public class CaeserCipher {

	public static void main(String[] args) {
		Scanner scnr = new Scanner(System.in);
        String input;
        boolean running = true;
        
		String  yesOrNo;
		String yes = "Yes";
		String no = "No";
        
        while(running) {
        	System.out.println("Enter a sequence of letters you'd like to encrypt usig the Caeser Cipher: ");
	        input = scnr.nextLine();
	        
	        String shifted = shiftString(input);
	        System.out.println(shifted); 
	        
	        System.out.println("Would you like generate another password? \"Yes\", or \"No\".");
			yesOrNo = scnr.nextLine();
			
			if (yesOrNo.equalsIgnoreCase(yes)) {
				running = true;
			}
			
			else if (yesOrNo.equalsIgnoreCase(no)) {
				System.out.println("Thank you for using this program!");
				running = false;
				scnr.close();
			}
        }
	}

    public static String shiftString(String input) {
        StringBuilder result = new StringBuilder();

        for (char c : input.toCharArray()) {
            if (c >= 'a' && c <= 'z') {
                result.append((char) ('a' + (c - 'a' + 3) % 26));
            } else if (c >= 'A' && c <= 'Z') {
                result.append((char) ('A' + (c - 'A' + 3) % 26));
            } else {
                result.append(c);
            }
            
        }

        return result.toString();
    }

}

