package getset;

class Rectangle {
    private double length;
    private double breadth;

    public double getLength() {
        return length;
    }

    public double getBreadth() {
        return breadth;
    }

    public void setLength(double l) {
        // length = l;
        if (l >= 0)
            length = l;
        else
            length = 0;
    }

    public void setBreadth(double b) {
        // breadth = b;
        if (b >= 0)
            breadth = b;
        else
            breadth = 0;
    }

    public double area() {
        // return length * breadth;
        return getLength() * getBreadth();
    }

    public double perimeter() {
        return 2 * (length + breadth);
    }

    public boolean isSqure() {
        // return breadth == length;

        if (length == breadth) {
            return true;
        } else {
            return false;
        }
    }
}

public class Rec {

    public static void main(String[] args) {

        Rectangle r = new Rectangle();
        r.setLength(-10.5);
        r.setBreadth(5.5);

        System.out.println("Area: " + r.area());
        System.out.println("Parimeter: " + r.perimeter());
        System.out.println("It it a Squre: " + r.isSqure());
        System.out.println();

        System.out.println("Length " + r.getLength());
        System.out.println("Length " + r.getBreadth());

    }
}
