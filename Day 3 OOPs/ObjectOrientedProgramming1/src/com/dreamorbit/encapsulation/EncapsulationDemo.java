package com.dreamorbit.encapsulation;

public class EncapsulationDemo {
    public static void main(String[] args) {
        RoomTemperature roomTemperature = new RoomTemperature();

        roomTemperature.setTemperature(10);
        roomTemperature.setTemperature(100);
        roomTemperature.setTemperature(22);
        System.out.println("Room Temperature is =" +roomTemperature.getTemperature());
    }
}
class RoomTemperature{
    private int temperature;

    public int getTemperature() {
        return temperature;
    }

    public void setTemperature(int temperature) {
        if(temperature>17 && temperature<30) {
            this.temperature = temperature;
        }else{
            System.out.println("You don't want me to live");
        }
    }
}
