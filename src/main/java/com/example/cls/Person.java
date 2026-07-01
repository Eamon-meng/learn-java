package com.example.cls;

public class Person {
    int health;// 血量
    int attack;// 攻击力
    String name;

    Person(int _health, int _attack, String _name) {
        health = _health;
        attack = _attack;
        name = _name;
    }

    // 攻击
    void hit(Person p) {
        p.health -= attack;
        p.attack -= attack;
    }

    // 休息
    void rest() {
        health += 10;
    }
}
