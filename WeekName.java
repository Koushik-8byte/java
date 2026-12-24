public  class WeekName{
    int n;
    public WeekName()
    {

    }
    public WeekName(int n)
    {
        this.n=n;
        switch(n)
        {
            case 1-> System.out.println("Sunday");
            case 2-> System.out.println("Monday");
            case 3-> System.out.println("Tuesday");
            case 4-> System.out.println("wednesday");
            case 5-> System.out.println("Thursday");
            case  6-> System.out.println("Fridayday");
            case 7-> System.out.println("Saturday");
            default -> System.out.println("Invalid!!!");
        }
    }
}