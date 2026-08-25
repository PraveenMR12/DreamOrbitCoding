package com.dreamorbit.multi_thread_demo.inter_thread_communication;

public class InterThreadCommunicationDemo {
    public static void main(String[] args) {
        Food food = new Food();
        Chef chef = new Chef("Chef", food);
        Customer customer = new Customer("customer", food);
        chef.start();
        customer.start();

    }
}

class Food{
    boolean foodAvailable = false;
    public synchronized void cookFood() throws InterruptedException {
        if(foodAvailable){
            wait();
        }
        System.out.println("Cooking Food");
        foodAvailable = true;
        notify();
    }
    public synchronized void orderFood() throws InterruptedException {

        if(!foodAvailable){
            wait();
        }
            System.out.println("Ordering Food");
            foodAvailable = false;
            notify();


    }
}
class Chef extends Thread{
    Food food;
    public Chef(String name, Food food) {
        super(name);
        this.food = food;
    }


    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            try {
                food.cookFood();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

    }
}
class Customer extends Thread{
    Food food;

    public Customer(String name, Food food) {
        super(name);
        this.food = food;
    }

    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {

            try {
                food.orderFood();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        }
    }
}