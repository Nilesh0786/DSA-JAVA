package Day19;

public class MotorCycle extends Vehicle {
    public String handleBatStyle;
    public String suspensionType;

    MotorCycle(String name, String model, int noOfTyres,String handleBarStyle,String suspensionType) {
        super(name, model, noOfTyres);
        this.handleBatStyle=handleBarStyle;
        this.suspensionType=suspensionType;
    }
public void wheelie(){
        System.out.println("wheelie");
}
}
