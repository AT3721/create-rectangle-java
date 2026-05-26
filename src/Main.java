import src.Rectangle;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter width: ");
        double width = scanner.nextDouble();
        System.out.print("Enter height: ");
        double height = scanner.nextDouble();
        System.out.println();

        Rectangle rec = new Rectangle(width, height);

        System.out.println("Your rectangle: \n" + rec.display());
        System.out.println("Perimeter of the rectangle: " + rec.getPerimeter());
        System.out.println("Area of the rectangle: " + rec.getArea());

    }
}
