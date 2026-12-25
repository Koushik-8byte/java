class PointsOnCoordanatesLies
{
    int x ,y;
    public PointsOnCoordanatesLies(){

    }
    public PointsOnCoordanatesLies(int x,int y)
    {
        this.x=x;
        this.y=y;
    }
    public static void pointsOnCoordanatesLies(int x, int y)
    {
        if(x==0&&y==0)
            System.out.println("The points lies in Origin!!"+x+" "+y);
       else if(x>0&&y>0)
            System.out.println("The points lies in Q1 quadrant"+x+" "+y);
        else if(x>0&&y<0)
            System.out.println("The points lies in Q2 quadrant"+x+" "+y);
        else if(x<0&&y<0)
            System.out.println("The points lies in Q3 quadrant"+x+" "+y);
        else if(x<0&&y>0)
            System.out.println("The points lies in Q4 quadrant"+x+" "+y);
        else if(y==0)
            System.out.println("The points lies On X-Axis quadrant"+x+" "+y);
        else
            System.out.println("The points lies On Y-Axis quadrant"+x+" "+y);
    }
}