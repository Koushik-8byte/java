public class GreetingTime{
    int time;
    public GreetingTime()
    {

    }
    public GreetingTime(int time)
    {
        this.time=time;
    }
    public static void greet(int time)
    {
     //   String Length=String.valueOf(time);
//        if(Length.length()<2)
//        {
        if (time >= 0 && time <= 24 )
        {

            if (time >= 0 && time <= 12) {
                System.out.println("Goodmorning!");
            } else if (time >= 12 && time <= 18) {
                System.out.println("Good Afternoon!");
            } else if (time >= 18 && time <= 22) {
                System.out.println("Good Evening");
            } else {
                System.out.println("Good Night!");
            }
        }
        else {
           System.out.println("Enter a ValidTIme");
       }
    }
}