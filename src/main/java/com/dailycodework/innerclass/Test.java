package com.dailycodework.innerclass;

public class Test {
    public static void main(String[] args) {
        Computer computer = new Computer("Mac","K","Ubuntu");
        computer.getOs().displayInfo();
    }
}
