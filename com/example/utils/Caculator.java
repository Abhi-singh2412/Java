package com.example.utils;

import com.example.geometry.Circle;
import com.example.geometry.Rectangle;

public class Caculator {

    public static void main(String[] args) {
        Circle c = new Circle(5);
        Rectangle r = new Rectangle(10, 20);
        double circle_area = Math.PI * Math.pow(c.radius, 2);
        double reactangle_Area = r.length * r.breadth;

        System.out.println("Circle Area: " + circle_area);
        System.out.println("Rectangle Area: " + reactangle_Area);

    }
}
