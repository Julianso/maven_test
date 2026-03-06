package org.itk.geometry.lib;

public record Triangle(double a, double b, double c) {

    public double getArea() {
        double s = (a + b + c) / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    public double getPerimeter() {
        return a + b + c;
    }

    @Override
    public String toString() {
        return this.getClass().getName() + "; Area: " + this.getArea() +
                "; Perimeter: " + this.getPerimeter();
    }
}
