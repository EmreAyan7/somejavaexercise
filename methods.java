
import java.util.Scanner;
public class methods {
    
 static int square(int number){

   return number*number;  
}

public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);
   System.out.print("give me number for square");
   int number = scanner.nextInt();
   int result = square(number);

   System.out.println("square of 5 is:"+ result);
}
}