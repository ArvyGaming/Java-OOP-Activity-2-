/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lesson_learn;

/**
 *
 * @author DAHIROC_CPE113
 */
class EngineeringPoint {
    // Private attributes
    private double x;
    private double y;

    // Constructor
    public EngineeringPoint(double x, double y) {
        this.x = x;
        this.y = y;
    }

    // Setter methods
    public void setX(double x) {
        this.x = x;
    }

    public void setY(double y) {
        this.y = y;
    }

    // Getter methods
    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    // Calculate distance between two points
    public double calculateDistance(EngineeringPoint point) {
        double differenceX = point.x - this.x;
        double differenceY = point.y - this.y;

        return Math.sqrt(
            Math.pow(differenceX, 2) +
            Math.pow(differenceY, 2)
        );
    }

    // Calculate slope between two points
    public double calculateSlope(EngineeringPoint point) {
        double differenceX = point.x - this.x;
        double differenceY = point.y - this.y;

        if (differenceX == 0) {
            return Double.NaN;
        }

        return differenceY / differenceX;
}
}
