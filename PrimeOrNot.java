class PrimeOrNot{
    int n;
    public PrimeOrNot()
    {

    }
    public PrimeOrNot(int n)
    {
        this.n=n;
    }
    public boolean primeOrNot(int n)
    {
        if(n>0)
        {
            boolean prime =n>1;
            for(int i=2;i<=n/1;i++)
            {
                if(n%i==0)
                {
                    prime=false;
                    break;
                }
            }
            if(prime)
                System.out.println("It is a PrimeNumber!!!");
            else
                System.out.println("It is Not a PrimeNumber!!!");
        }
        return false;

    }
}