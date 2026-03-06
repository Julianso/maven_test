package org.itk.geometry.lib;

public record Circle(double radius) {

    public double getPerimeter() {
        return Math.PI * radius * 2;
    }

    public double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public String toString() {
        return this.getClass().getName() + "; Radius: " + this.radius + "; Perimeter: " + this.getPerimeter() +
                "; Area: " + this.getArea();
    }

}
