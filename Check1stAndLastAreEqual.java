class Check1stAndLastAreEqual
{
    int n;
    public Check1stAndLastAreEqual()
    {

    }
    public Check1stAndLastAreEqual(int n)
    {
        this.n=n;
    }
    public void check1stAndLastAreEqual(int n)
    {
        String number=String.valueOf(n);
        if(number.length()==4)
        {
            if(number.charAt(0)==number.charAt(3))
            {
                System.out.println("The first and Last Numbers are Same!!");
            }
            else
                System.out.println("The first and Last Numbers are Not Same!!");
        }
        else{
            System.out.println("Give a Four Digit Number!!");
        }
    }
}