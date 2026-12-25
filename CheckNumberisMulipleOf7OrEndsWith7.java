class CheckNumberisMulipleOf7OrEndsWith7
{
    int n;
    public CheckNumberisMulipleOf7OrEndsWith7()
    {

    }
    public CheckNumberisMulipleOf7OrEndsWith7(int n)
    {
        this.n=n;
    }
    public static void checkNumberisMulipleOf7OrEndsWith7(int n)
    {
        String number=String.valueOf(n);
        //char lastChar=number.charAt()-1);
        if(n>0)
        {
            if(n%7==0&&Integer.parseInt(String.valueOf(number.charAt(number.length()-1)))==7)
            {
                System.out.println("It is a Multiple Of 7 and Ends with 7 !!!!");
            }
            else if(n%7==0)
            {
                System.out.println("It is a Multiple Of 7 !!!");
            }
            else if(n%10==7)
            {
                System.out.println("It is Not A Multiple of 7 ! The Digit Ends with  7 !!!!");
            }
            else
                System.out.println("It is Not A Multiple of 7 ! The Digit Not Ends with  7 !!!!");
        }
    }
}