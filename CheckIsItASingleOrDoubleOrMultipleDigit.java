class CheckIsItASingleOrDoubleOrMultipleDigit{
    int n;
    public CheckIsItASingleOrDoubleOrMultipleDigit()
    {

    }
    public CheckIsItASingleOrDoubleOrMultipleDigit(int n)
    {
        this.n=n;
    }
    public  static void checkIsItASingleOrDoubleOrMultipleDigit(int n)
    {
        String number=String.valueOf(n);
        if(number.length()==1)
        {
            System.out.println("Single Digit !!!!!");
        }
        else if(number.length()==2)
        {
            System.out.println("Double Digit !!!!!");
        }
        else{
            System.out.println("Multi Digit !!!!");
        }
    }
}
