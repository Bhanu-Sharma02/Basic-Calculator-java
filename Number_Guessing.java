import java.util.Random;
import java.util.Scanner;
public class st{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Random randa=new Random();
        int number=randa.nextInt(100)+1;
        // System.out.println(number);
        int guess=0;
        int attempt=0;
        System.out.println("Welcom To Number Guessing Game ");
        while(number!=guess){
             System.out.print("  Enter The Number from 0 to 100 :");
        guess=sc.nextInt();
            if(guess<number){ 
                attempt++;
                 System.out.println("Too Low "+" and  Your Attempt is :"+attempt);
                // break;
            }
            else if(guess>number){
                attempt++;
                 System.out.println("Too High "+"and  Your Attempt is :"+attempt );
                // break;
            }
            else{
                attempt++;
                System.out.print("Correct You Guessed "+"In  Attempt :"+attempt);
                // break;
            }
        }
    }
}
