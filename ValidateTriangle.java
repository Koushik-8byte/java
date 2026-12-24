import java.util.*;
class ValidateTriangle{
public ValidateTriangle(int a,int b,int c) {

    if (a + b > c && a + c > b && b + c > a) {
        System.out.println("This 3 values can form a Valid Triangle!");
        if (a == b && b == c && c == a) {
            System.out.println("It is a Equalaterial Triangle !");
        } else if (a == b || b == c || c == a) {
            System.out.println("It is an IsoScalen Triangle !");
        } else {
            System.out.println("It is an Scalen Triangle!");
        }
    } else {
        System.out.println("The 3 values not form a Valid Triangle ");
    }

}


}