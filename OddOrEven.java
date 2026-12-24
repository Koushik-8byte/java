public class OddOrEven{
    int n1,n2;
    public OddOrEven()
    {

    }
    public OddOrEven(int n1,int n2)
    {
        this.n1=n1;
        this.n2=n2;
    }
    public static  void oddOrEven(int n1, int n2)
    {
        if(n1>0 && n2>0)
        {
             if((n1&1)==0 && (n2&1)==0)
            {
                System.out.println("Both are Even Numbers:");
            }
            else if ((n1&1)==1 &&(n2&1)==1)
            {
                System.out.println("Both are Odd Numbers:");
            }
            else if((n1&1)==0)
        {
            System.out.println(n1+" is a Even number"+n2 +" is a Odd Number");
        }
            else if ((n2&1)==0)
        {
            System.out.println(n1+" is an Odd number"+n2 +" is an Even Number");
        }


        }
        else
            System.out.println("Enter a Postive Number!!");
    }

}