package Day19;

public class Main {
    public static void main(String[] args) {
        Car c = new Car("Maruti","800",4,5,"auto");
        c.startAc();

        c.startEngine();
        c.stopEngine();
      MotorCycle m = new MotorCycle("ola","s",2,"u","Hard");
      m.startEngine();
      m.wheelie();
      m.stopEngine();

    }
}
