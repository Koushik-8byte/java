import java.util.*;
class DivisibleByBoth3and5{
 public static void main(String[] args) {
     Scanner sc= new Scanner(System.in);
     System.out.println("Enter a number:");
     int n= sc.nextInt();
     if (n%3==0 && n%5==0)
     {
         System.out.println("Divisible by Both 3 and 5 !");
     }
     else{
         System.out.println(" Not Divisible by Both 3 and 5 !");
     }

    }
}