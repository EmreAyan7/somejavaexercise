
import java.util.Scanner;


public class Gradecheck{
    public static void main(String[] args ){
        Scanner scanner = new Scanner(System.in);

      System.out.print("Enter your grade");
      int grade = scanner.nextInt();

      if (grade >=50) {
        System.out.println("PASSED,your grade is:" + grade);
      }
      else {
        System.out.println("Failed");

      }
    }
}
    
     