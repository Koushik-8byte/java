class Finding3rdAngleFromTakingRemaining2AnglesInTriangle{
   int x=0,y=0,z=0,sumOfInteriorAnglesInTriangle=180;
//    x=0;
//    y=0;
//    z=0;
//    sumOfInteriorAnglesInTriangle=180;
    public Finding3rdAngleFromTakingRemaining2AnglesInTriangle(){}
    public Finding3rdAngleFromTakingRemaining2AnglesInTriangle(int x,int y,int z)
    {

        this.x=x;
        this.y=y;
        this.z=z;
        //System.out.println("Enter any two values and Another one AS '0' !!");
        if(x==0)
        {
            int remianingAngle=x+y+z;
            x=sumOfInteriorAnglesInTriangle-remianingAngle;
            System.out.println("The Another Unfined Angle Value is : "+x+" !");
        }
        else if(y==0)
        {
            int remianingAngle=x+y+z;
            y=sumOfInteriorAnglesInTriangle-remianingAngle;
            System.out.println("The Another Unfined Angle Value is : "+y+" !");
        }
        else if(z==0)
        {
            int remianingAngle=x+y+z;
            z=sumOfInteriorAnglesInTriangle-remianingAngle;
            System.out.println("The Another Unfined Angle Value is : "+z+" !");
        }
    }

}