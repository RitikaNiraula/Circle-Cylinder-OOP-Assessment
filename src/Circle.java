public class Circle {

    private double radius;
    private String color;

    //Constructors
    public Circle(){
        radius=1;
        color="Red";
    }
    public Circle(double radius,String color){
        this.radius=radius;
        this.color=color;
    }

    public Circle(String color){
        radius=5;
        this.color=color;
    }

    //getter and setter
    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public double getArea(){
        double area= Math.PI*radius*radius;
        return area;

    }


    public String toString() {
        return  ("The radius of circle is  "+radius+
        " and color is: "+color+" and area is "+getArea());

    }
}
