package costan;

import java.io.FileWriter;
import java.io.IOException;

public class W3A4costan {
	public static void main(String[]args) {
		try (FileWriter writer =
				new FileWriter("Costan.txt", true)){
			
			writer.write("\ntoday i learned FileWriter.");
			System.out.println("new text added.");
		} catch (IOException e) {
			System.out.println("unable to update file.");
		}
	}

}