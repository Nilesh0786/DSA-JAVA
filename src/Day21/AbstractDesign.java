package Day21;
//
//
//abstract class Bird{
//    abstract void fly();
//
//    abstract void eat();
//}
//
//class Sparrow extends Bird{
//    @Override
//    void fly(){
//        System.out.println("Sparrow flying");
//    }
//
//    @Override
//    void eat(){
//        System.out.println("Sparrow eating");
//    }
//}
//class Crow extends Bird{
//    @Override
//    void fly(){
//        System.out.println("Crow flying");
//    }
//
//    @Override
//    void eat(){
//        System.out.println("Crow eating");
//    }
//}
//
//public class AbstractDesign {
//    public static void doBirdsStuff(Bird b){
//        b.eat();
//        b.fly();
//    }
//    public static void main(String[] args) {
////        Bird b = new Sparrow();
////        b.fly();
////        b.eat();
////
////        Bird b1 = new Crow();
////        b1.fly();
////        b1.eat();
//
//  doBirdsStuff(new Sparrow());
//        doBirdsStuff(new Crow());
//
//    }
//
//}



interface Bird {
    void fly();

    void eat();
}


class Sparrow implements Bird {
    @Override
    public void fly() {
        System.out.println("Sparrow flying");
    }

    @Override
    public void eat() {
        System.out.println("Sparrow eating");
    }
}
class Crow implements Bird {
    @Override
    public void fly() {
        System.out.println("Crow flying");
    }

    @Override
    public void eat() {
        System.out.println("Crow eating");
    }
}

public class AbstractDesign{
    public static void doBirdsStuff(Bird b){
        b.eat();
        b.fly();
    }
    public static void main(String[] args) {
//        Bird b = new Sparrow();
//        b.fly();
//        b.eat();
//
//        Bird b1 = new Crow();
//        b1.fly();
//        b1.eat();

        doBirdsStuff(new Sparrow());
        doBirdsStuff(new Crow());

    }
}
