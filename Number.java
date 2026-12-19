import java.util.*;
class Number{
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter a Number :");
        int n= sc.nextInt();
        if(n<0){System.out.println("its a Negative ");}
        else if (n>0){System.out.println("its a Postive");}
        else {System.out.println("its equal to Zero");}

    }
}