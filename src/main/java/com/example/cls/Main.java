package com.example.cls;

public class Main {
    public static void main(String[] args) {

        Person player = new Person(100, 10, "ww");

        Person enemy = new Person(50, 5, "lj");

        player.hit(enemy);

        System.out.println(enemy.health);
        enemy.rest();
        System.out.println(enemy.health);
    }
}
