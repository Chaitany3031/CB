package com.dailycodework.innerclass;

public class Computer{
private String brand;
private String model;
private OperatingSystem os;

    public OperatingSystem getOs() {
        return os;
    }

    public Computer(String brand, String model, String osName){
    this.model=model;
    this.brand=brand;
    this.os=new OperatingSystem(osName);
}

static class USB{
        private String Type;

    public USB(String type) {
        Type = type;
    }

    public void display(){
        System.out.println("Type of USB is "+Type);
    }

    }
 class OperatingSystem{
    private String osName;
    public OperatingSystem(String osName){
        this.osName=osName;
    }
    public void displayInfo(){
        System.out.println("Computer model "+model+", os :"+osName);
    }
 }

}
