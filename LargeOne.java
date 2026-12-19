import java.util.*;
class LargeOne{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter two numbers!");
        System.out.print("Enter one number:");
        int a=sc.nextInt();
        System.out.print("Enter second number:");
        int b=sc.nextInt();
        if(a>b)
        {
            System.out.println(a+"is greater");
        }
        else
        {
            System.out.println(b+"is greater");
        }
    }
}