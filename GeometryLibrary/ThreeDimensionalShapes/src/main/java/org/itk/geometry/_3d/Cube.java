package org.itk.geometry._3d;

public record Cube(double side) {

    public double getArea() {
        return Math.pow(side, 2) * 6.0;
    }

    public double getVolume() {
        return Math.pow(side, 3);
    }

    @Override
    public String toString() {
        return this.getClass().getName() + "; Area: " + this.getArea() +
                "; Volume: " + this.getVolume();
    }

}
