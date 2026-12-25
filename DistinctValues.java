public class DistinctValues
{
    int n;
    public DistinctValues()
    {

    }
    public DistinctValues(int n)
    {
        this.n=n;
    }
    public void isDistinctDigits(int n)
    {
        String number=String.valueOf(n);
        if(number.charAt(0)==number.charAt(1)&&
                number.charAt(0)==number.charAt(2)&&
                number.charAt(1)==number.charAt(2))
        {

            System.out.println("same values");
        }
        else
            System.out.println("Distinct values");
    }
}