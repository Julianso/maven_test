package org.itk.geometry._3d;

public record Sphere(double radius) {

    public double getVolume() {
        return Math.PI * Math.pow(radius, 3) * (4.0 / 3.0);
    }

    public double getArea() {
        return Math.PI * Math.pow(radius, 2) * 4.0;
    }

    @Override
    public String toString() {
        return this.getClass().getName() + "; Area: " + this.getArea() +
                "; Volume: " + this.getVolume();
    }
}
