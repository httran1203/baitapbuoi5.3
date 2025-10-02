public class Main3 {
    public static void main(String[] args) {
        Circle myCircle1 = new Circle();
        System.out.println("radius: "+ myCircle1.getRadius());
         System.out.println("Area: "+ myCircle1.getArea());

         Circle myCircle2 = new Circle(10.0);
        System.out.println("radius: "+ myCircle2.getRadius());
         System.out.println("Area: "+ myCircle2.getArea());

    }
}
