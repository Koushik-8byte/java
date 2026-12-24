public class FactorOrNot{
    int num1,num2;
    public FactorOrNot()
    {

    }
    public FactorOrNot(int num1,int num2)
    {
        this.num1=num1;
        this.num2=num2;

    }
    public void factorOrNot(int num1,int num2)
    {
        if (num1>0 && num2 >0)
        {
            if(num1%num2==0&&num2%num1==0)
            {
                System.out.println(num1+"and "+num2+" are both multiples of each other!");
            }
            else if (num2%num1!=0) {
                System.out.println(num2+"is not a multiple of "+num1);

            }
            else if(num1%num2!=0)
            {
                System.out.println(num1+"is not a multiple of "+num2);
            }
            else {
                System.out.println(num1+"and "+num2+" are not multiples of each other!");
            }
        }
        else
            System.out.println("Enter postive Numbers!");
    }

}