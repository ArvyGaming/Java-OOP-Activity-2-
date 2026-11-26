/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lesson_learn;

/**
 *
 * @author DAHIROC_CPE113
 */
public class Lesson_Learn {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.out.println("===== ENGINEERING DISTANCE AND SLOPE ANALYZER =====");
        System.out.println();

        
        EngineeringPoint pointA = new EngineeringPoint(3, 4);
        EngineeringPoint pointB = new EngineeringPoint(9, 12);
        EngineeringPoint pointC = new EngineeringPoint(6, 8);

        
        System.out.printf("Point A: (%.2f, %.2f)%n",
                pointA.getX(), pointA.getY());

        System.out.printf("Point B: (%.2f, %.2f)%n",
                pointB.getX(), pointB.getY());

        System.out.printf("Point C: (%.2f, %.2f)%n",
                pointC.getX(), pointC.getY());

        System.out.println();

        
        System.out.println("Distance between A and B: "
                + String.format("%.2f", pointA.calculateDistance(pointB))
                + " units");

        double slopeAB = pointA.calculateSlope(pointB);

        if (Double.isNaN(slopeAB)) {
            System.out.println("Slope between A and B: Undefined");
        } else {
            System.out.printf("Slope between A and B: %.2f%n", slopeAB);
        }

        System.out.println();

       
        System.out.println("Distance between A and C: "
                + String.format("%.2f", pointA.calculateDistance(pointC))
                + " units");

        double slopeAC = pointA.calculateSlope(pointC);

        if (Double.isNaN(slopeAC)) {
            System.out.println("Slope between A and C: Undefined");
        } else {
            System.out.printf("Slope between A and C: %.2f%n", slopeAC);
        }

        System.out.println();

        
        System.out.println("Distance between B and C: "
                + String.format("%.2f", pointB.calculateDistance(pointC))
                + " units");

        double slopeBC = pointB.calculateSlope(pointC);

        if (Double.isNaN(slopeBC)) {
            System.out.println("Slope between B and C: Undefined");
        } else {
            System.out.printf("Slope between B and C: %.2f%n", slopeBC);
        }
    }
    
}
