import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Main {
    /*
     The following code is for student management
     You can update by yourself
     */

     static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        String prompt = """
            Choose one option:
            1. Show all students
            2. Add a student
            3. Delete a student
            4. Exit
        """;
    
        while (true){
            System.out.println(prompt);
            int num = input.nextInt();
            if (num<1 || num>4) {
                continue;
            }
            if (num==1){
                //show all
                showAllStudents();
            }else if (num==2){
                //add student
                addStudent();
            }else if (num==3){
                //delete student
                deleteStudent();
            }else{
                System.out.println("Exit...");
                break;
            }
        }
      }
    private static void showAllStudents(){
        try {
            Scanner reader = new Scanner(new File("students.txt"));
            while (reader.hasNextLine()) {
                System.out.println(reader.nextLine());
                }
                reader.close();
            } catch (FileNotFoundException error) {
                System.out.println("File is not found");
                }
           
            }

   
    private static void addStudent(){
        System.out.print("Enter student id: ");
        
        int id = input.nextInt();
        input.nextLine();
        
        System.out.print("Enter name of student: ");
        
        String name = input.nextLine();
        
        System.out.print("Enter GPA: ");
        double gpa = input.nextDouble();

        try {
            PrintWriter out = new PrintWriter(new FileWriter("students.txt", true));
                out.println(id + "," + name + "," + gpa);
                out.close();
        } catch (IOException error) {
            System.out.println("Could not save student to the directory.");
            }
        }


    
 
    private static void deleteStudent(){
        ArrayList<String> studentinfo = new ArrayList<>();
        System.out.println("Enter the id that you would like to delete: ");
        int id = input.nextInt();
        input.nextLine();

       
         try {
            Scanner reader = new Scanner(new File("students.txt"));
            while (reader.hasNextLine()) {
                studentinfo.add(reader.nextLine());
                }
                reader.close();
            } catch (FileNotFoundException error) {
                System.out.println("File is not found");
                }
           
           
           ArrayList<String> remaining = new ArrayList<>();
           for (int i = 0; i < studentinfo.size(); i++) {
                String[] section = studentinfo.get(i).split(",");
                 if (!section[0].equals(String.valueOf(id))){
                    remaining.add(studentinfo.get(i));
                
                    }
                 }
              
              try {
              
                PrintWriter out = new PrintWriter(new FileWriter("students.txt"));

                for (int i =0; i < remaining.size(); i++) {
                    out.println(remaining.get(i));
                    }
                    out.close();

                }
                 catch (IOException error) {
                    System.out.println("Can't save changes.");
                    }
}

}