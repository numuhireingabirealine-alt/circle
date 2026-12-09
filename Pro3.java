/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.student.pro3;

/**
 *
 * @author PC
 */
class Circle {
    private double radius;

    public Circle(double radius) {
        if (radius >= 0) {
            this.radius = radius;
        }
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        if (radius >= 0) {
            this.radius = radius;
        }
    }

    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}

public class Pro3 {
    public static void main(String[] args) {
        Circle c = new Circle(5);

        System.out.println(c.getRadius());
        System.out.println(c.calculateArea());
    }
}
