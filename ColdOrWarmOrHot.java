import java.util.*;
class ColdOrWarmOrHot{
 public static void main(String[] ags) {
     Scanner sc=new Scanner(System.in);
     System.out.println("Enter your Temparature:");
     int temparature =sc.nextInt();
     if(temparature<=10)
     {
         System.out.println(temparature+"is a 'COLD' temparature");
     }
     else if(temparature>10&&temparature<=30)
     {
         System.out.println(temparature+"is a 'WARM' temparature");
     }
     else{
         System.out.println(temparature+"is a 'HOT' temparature");
     }


    }
}