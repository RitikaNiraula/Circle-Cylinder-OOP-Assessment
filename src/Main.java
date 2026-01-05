
public class Main {
    public static void main(String[] args) {

        Circle c=new Circle();
        System.out.println("The radius is "+c.getRadius());
        System.out.println("The color is "+c.getColor());
        System.out.println("The area is "+c.getArea());
        System.out.println(c.toString());

        Cylinder cy=new Cylinder();
        System.out.println("The height is "+cy.getHeight());
        System.out.println("The area is "+cy.getArea());
        System.out.println(cy.Volume());
        System.out.println(cy.getBaseArea());
        System.out.println(cy.toString());



    }
}