class Cylin{

    public double redius;
    public double height;

    public double lidArea() {
        return Math.PI * redius * redius;
    }

    public double totalSurfaceArea() {
        return 2 * lidArea() + circumference() * height;
    }

    public double circumference() {
        return 2 * Math.PI * redius;
    }

    public double volume() {
        return lidArea() * height;
    }

}

public class cylinderTest {
    public static void main(String[] args) {
        Cylin c = new Cylin();

        c.redius = 7;
        c.height = 10;

        System.out.println("Lid Area :" + c.lidArea());
        System.out.println("Total area: "+c.totalSurfaceArea());
        System.out.println("Volume: "+ c.volume());

    }
}

