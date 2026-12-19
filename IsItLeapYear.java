import java.util.*;
class IsItLeapYear{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter a year:");
        int year= sc.nextInt();
        if(year%4==0)
        {
            System.out.println("Its a Leap year!");
        }
        else
        {
            System.out.println("Its not a Leap year!");
        }

    }
}