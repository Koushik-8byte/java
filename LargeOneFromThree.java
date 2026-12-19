import java.util.*;
class LargeOneFromThree{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a,b,c;
        System.out.println("Enter three values!");
        System.out.println("Enter one value:");
        a=sc.nextInt();
        System.out.println("Enter Second values:");
        b=sc.nextInt();
        System.out.println("Enter third value:");
        c=sc.nextInt();
        if(a>b && a>c)
        {
            System.out.println(a+"is Larger");
        }
        else if(b>c)
        {
            System.out.println(b+"is Larger");
        }
        else if(a==b&&a==c)
        {
            System.out.println("All are Equal!");
        }
        else{
            System.out.println(c+"is Larger");
        }





    }
}