package costan;

import java.io.FileWriter;
import java.io.IOException;

public class W3A1costan {
	public static void main(String[] args) {
		try (FileWriter writer = new FileWriter("Tristhan Angelou.txt")){
			writer.write("welcome to java file handling!");
			System.out.println("Text successfully written.");
		} catch (IOException e) {
			System.out.println("Error writing to file");
		}
	}

}
