class Currency{
    int n;
    public Currency(){}
    public Currency(int n){this.n=n;}
    public static void currency(int n)
    {
        if(n>=100)
        {
        if(n%2000==0)
            System.out.println("You can get :"+n/2000+" 2000$ Notes !");
        else if(n%500==0)
            System.out.println("You can get :"+n/500+" 500$ Notes !");
        else if(n%100==0)
            System.out.println("You can get :"+n/100+" 100$ Notes !");
        }
        else
            System.out.println("Enter Amout Above Hundred$ !!");
    }
}