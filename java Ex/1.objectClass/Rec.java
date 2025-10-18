class Rectangle {
    public double length;
    public double breadth;

    public double area() {
        return length * breadth;
    }

    public double perimeter() {
        return 2 * (length + breadth);
    }

    public boolean isSqure() {
        // return breadth == length;

        if ( length == breadth) {
            return true;
        } else {
            return false;
        }
    }
}

public class Rec {

    public static void main(String[] args) {
            
        Rectangle r1 = new Rectangle();

        r1.length = 10.5;
        r1.breadth = 5.5;

        System.out.println("Area: "+r1.area());
        System.out.println("Parimeter: "+ r1.perimeter());
        System.out.println("It it a Squre: "+ r1.isSqure());
      
    }
}
