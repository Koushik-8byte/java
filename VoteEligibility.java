class VoteEligibility
{
    int age;
    public VoteEligibility()
    {

    }
    public VoteEligibility(int age)
    {
        if (age>18)
        {
            System.out.println("Your are eligible to Vote !!");
            System.out.println();
        }
        else
            System.out.println("Not Eligibele to Vote !!");
    }
}