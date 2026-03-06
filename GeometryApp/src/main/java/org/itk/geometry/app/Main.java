package org.itk.geometry.app;

import org.itk.geometry.lib.Circle;
import org.itk.geometry.lib.Rectangle;
import org.itk.geometry.lib.Triangle;
import org.itk.geometry._3d.Cube;
import org.itk.geometry._3d.Sphere;

public class Main {

    public static void main(String[] args) {

        Circle circle = new Circle(10);
        System.out.println(circle);

        Triangle triangle = new Triangle(10, 10, 10);
        System.out.println(triangle);

        Rectangle rectangle = new Rectangle(10, 10);
        System.out.println(rectangle);

        Sphere sphere = new Sphere(10);
        System.out.println(sphere);

        Cube cube = new Cube(10);
        System.out.println(cube);
    }
}
