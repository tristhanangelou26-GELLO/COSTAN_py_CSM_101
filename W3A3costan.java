package costan;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;




public class W3A3costan {
	public static void main(String[] args) {
		try (
				FileReader reader = new FileReader("source.txt");
				FileWriter write = new FileWriter("copy.txt")
				){
			int ch;
			
			while ((ch = reader.read()) != -1) {
				write.write(ch);
				
			}
			
			System.out.println("file copied successfully.");
		} catch (IOException e) {
			   System.out.println("file operation failed.");
		}
	}

}
