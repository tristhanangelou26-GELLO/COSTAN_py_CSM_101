package costan;

import java.io.FileReader;
import java.io.IOException;

public class W3A2costan {
	public static void main(String[]args) {
		try (FileReader reader = new FileReader("Tristhan Angelou.txt")){
			int ch;
			
			while((ch = reader.read()) != -1) {
				System.out.print((char) ch);
			}
		} catch (IOException e) {
			System.out.print("ERROR READING FILE.");
		}
	}

}
