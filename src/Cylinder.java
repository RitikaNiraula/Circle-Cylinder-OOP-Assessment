public class Cylinder extends Circle{

   private double radius;
   private String color;
    private double height;

    //Constructors
    public Cylinder(){
        super();
        height=1;
    }
    public Cylinder(double height){
        super();
        this.height=height;
    }


    //getter and setter
    public double getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }


    public double getArea() {
        double area_of_circle=super.getArea();
        double area_of_cylinder=2*Math.PI*radius*height+2*area_of_circle;
        return area_of_cylinder;
    }

    public String Volume(){
        double area_of_circle=super.getArea();
        return "The volume is: "+area_of_circle*height;
    }

    public String getBaseArea(){
        double baseArea=super.getArea();
        return "The base area is : "+baseArea;
    }

    @Override
    public String toString() {
        return (Volume()+" The area is "+getArea()+" "+getBaseArea());

    }
}
