class Student {

    public int roll;
    public String name;
    public String course;
    public int m1, m2, m3;

    public int total() {
        return m1 + m2 + m3;
    }

    public float avarage() {
        return (float) total() / 3;
    }

    public char grade() {
        if (avarage() >= 60)
            return 'A';
        else {
            return 'B';
        }
    }

    public String  Detalis(){ //toString
        return "Roll no: " + roll + "\n" + "Name: " + name + "\n" + "Course: " + course + "\n";
    }
    
   /*  public String  toString(){ //toString
        return "Roll no: " + roll + "\n" + "Name: " + name + "\n" + "Course: " + course + "\n";
    }*/

}

public class StudentTest {
    public static void main(String[] args) {
        Student s = new Student();

        s.roll = 239007075;
        s.name = "Enjoy";
        s.course = "SWE";
        s.m1 = 70;
        s.m2 = 80;
        s.m3 = 65;
        
        System.out.println("Total: "+ s.total());
        System.out.println("Avarage: " + s.avarage());


        //System.out.println("Details:\n"+s.Detalis()); 
        System.out.println("Details:\n"+s);//toString
       // System.out.println("\n");
       // System.out.println("Name: "+s.name);
       // System.out.println("Course: "+s.course);


    }
}
