class PrimeOrNot{
    int n;
    public PrimeOrNot()
    {

    }
    public PrimeOrNot(int n)
    {
        this.n=n;
    }
    public void primeOrNot(int n)
    {
        if(n>0)
        {
            if(n%1==0&&n%n==0&&n%2==0||n%3==0)
            {
                System.out.println("Its is not a prime Number !!!");
            }
            else
                System.out.println("Prime NUmber!!");
        }
        else
            System.out.println("Enter a Postive Integer");
    }
}