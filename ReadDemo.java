import java.io.File;
import java.util.Scanner;
import java.io.FileNotFoundException;

public class ReadDemo {
	public static void main(String[] args) {
		try {
			Scanner reader = new Scanner(new File("students.txt"));
			while (reader.hasNextLine()) {
				System.out.println(reader.nextLine());
			}
			reader.close();
		} catch (FileNotFoundException e) {
			System.out.println("Could not find students.txt");
		}
		}
	}
