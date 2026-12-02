package Day20;

public class Polymorphism {
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }
    public static class Shape{
        void draw(){
            System.out.println("Shape is drawing ");
        }

    }
    public static class Circle extends Shape{
        void draw(){
            System.out.println("Circle  is drawing ");
        }
    }
    public static class Rectangle extends Shape{
        void draw(){
            System.out.println("rectangle  is drawing ");
        }
    }

    public static void main(String[] args) {
        Polymorphism p = new Polymorphism();
         Circle c = new Circle();
         //c.draw();
        doDrawing(c);
         Rectangle r = new Rectangle();
         r.draw();

        //System.out.println(p.add(1,2));
        //System.out.println(p.add(1,2,3));

        //downCasting'

    }

    public static void doDrawing(Shape s){
        s.draw();//polymorphic
    }
}