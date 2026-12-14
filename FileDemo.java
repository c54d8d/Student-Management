import java.io.PrintWriter;
import java.io.FileNotFoundException;

public class FileDemo {
	public static void main(String [] args) throws FileNotFoundException {
	PrintWriter out = new PrintWriter("students.txt");
	out.println("101,Lucy,3.8");
	out.println("102,Sam, 3.2");
	out.close();
	}
}