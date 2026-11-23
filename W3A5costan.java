package costan;

import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;

public class W3A5costan {
	public static void main(String[]args) {
		try (
		      FileReader reader = new FileReader("input.txt");
		      FileWriter writer = new FileWriter("uppercase.txt")
			){
			
			int ch;
			
			while ((ch = reader.read())!= -1) {
				char letter = (char) ch;
				writer.write(Character.toUpperCase(letter));
			}
			
			System.out.println("uppercase file created.");
		} catch (IOException e) {
			System.out.println("file processing error.");
			
		}
		
	}

}
