package org.itk.geometry.lib;

public record Rectangle(double width, double height) {

    public double getPerimeter() {
        return (width + height) * 2;
    }

    public double getArea() {
        return width * height;
    }

    @Override
    public String toString() {
        return this.getClass().getName() + "; Area: " + this.getArea() +
                "; Perimeter: " + this.getPerimeter();
    }

}
