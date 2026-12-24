public  class MonthName{
    int n;
    public MonthName()
    {

    }
    public MonthName(int n)
    {
        this.n=n;
        switch(n)
        {
            case 1-> System.out.println("JAN");
            case 2-> System.out.println("FEB");
            case 3-> System.out.println("March");
            case 4-> System.out.println("Aprial");
            case 5-> System.out.println("May");
            case  6-> System.out.println("June");
            case 7-> System.out.println("July");
            case 8-> System.out.println("Aug");
            case 9-> System.out.println("Sept");
            case 10-> System.out.println("Oct");
            case 11-> System.out.println("Nov");
            case 12-> System.out.println("Dec");
            default -> System.out.println("Invalid!!!");
        }
    }
}