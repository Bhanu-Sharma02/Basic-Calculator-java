import java.util.Scanner;
public class basic_calculator{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a;
          System.out.println("---------------------------------");
        System.out.println("         Basic Calculator      ");
        System.out.println("----------------------------------");
        System.out.print("Enter The Value of a :");
        a=sc.nextInt();
        System.out.print("Enter The Value of b :\n");
         int b=sc.nextInt();
         System.out.print("Choose  Operation :\n");
         System.out.println("+ -> Addition");
         System.out.println("- -> Subtraction");
         System.out.println("* -> Multiplication");
         System.out.println("/ -> Division");
         System.out.print("Enter The Operation :");
        char ch=sc.next().charAt(0);
        System.out.println();
        System.out.println("------------------------");
           switch (ch) {
            case '+':
                System.out.print("Result:"+(a+b));
                break;
            case '-':
                System.out.print("Result:"+(a-b));
                break;
            case '*':
                System.out.print("Result:"+a*b);
                break;
            case '/':
                if(b>a) System.out.print("Result:"+(a/b));
                break;
            default:
                System.out.println("Invalid Operation");
        }
        System.out.println("\n------------------------");
     
    }
}