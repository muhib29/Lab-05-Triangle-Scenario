public class Main {
    public static void main(String[] args) {
        Triangle t1 = new Triangle();              
        Triangle t2 = new Triangle(5.0);            
        Triangle t3 = new Triangle(3.0, 4.0);       
        Triangle t4 = new Triangle(3.0, 4.0, 5.0); 
        Triangle t5 = new Triangle(t4);            

        System.out.println("Triangle objects created:  ");
        System.out.println(t1);
        System.out.println(t2);
        System.out.println(t3);
        System.out.println(t4);
        System.out.println(t5);

        System.out.println("Total Triangle objects created: " + Triangle.objectCount());
    }
}