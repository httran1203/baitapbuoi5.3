public class Circle {

    public double radius = 1.0 ;
    public String corlor = "blue" ;

    public Circle(){

    }
    public Circle( double r){
        radius = r;
    }
     public double getRadius(){
        return radius;

    }
    public double getArea(){
        return radius * radius * Math.PI;
        }

}