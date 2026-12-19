import java.util.*;
class OvelOrConsonent{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter a charecter:");
        //sc.nextLine();
        char a=sc.next().charAt(0);
        switch(a)
        {
            case'a'-> System.out.println(a+" is a Ovel");
            case'e'-> System.out.println(a+" is a Ovel");
            case'i'-> System.out.println(a+" is a Ovel");
            case'o'-> System.out.println(a+" is a Ovel");
            case'u'-> System.out.println(a+" is a Ovel");
            default -> System.out.println(a+" is a Consonant");
        }
    }
}