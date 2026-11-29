package Day19;

import java.util.Scanner;

public class Vehicle {
    public String name;
    public String model;
    public int noOfTyres;
     Vehicle(String name,String model,int noOfTyres)
    {
        this.name = name;
        this.model = model;
        this.noOfTyres = noOfTyres;

    }
    void startEngine()
    {
        System.out.printf("Engine is starting of %s : %s\n",name,model);

    }

    void stopEngine()
    {
        System.out.printf("Engine is stoping of %s : %s\n",name,model);

    }
}

