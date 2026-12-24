
class Marks{
    int marks;
    public Marks()
    {

    }
    public Marks(int marks)
    {
        this.marks=marks;
    }
public String  calculate(int marks) {

    if (marks >= 0 && marks <= 100) {
        if ( >= 90) {
            System.out.println("A GRADE");
        } else if (marks >= 80) {
            System.out.println("B GRADE");
        } else if (marks >= 70) {
            System.out.println("C GRADE");
        } else if (marks >= 60) {
            System.out.println("D GRADE");
        } else if (marks >= 50) {
            System.out.println("E GRADE");
        } else {
            System.out.println("Fail");
        }
    } else
        System.out.println("Please enter a valid input between 0-100!");


}

}