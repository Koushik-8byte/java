import java.util.*;
class OddOrEven{
  public  static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      System.out.println("Enter a Number :");
      int n= sc.nextInt();
      if((n&1)==0)
      {
          System.out.println("is  Even");
      }
      else
      {
          System.out.println("is Odd");
      }

    }
}