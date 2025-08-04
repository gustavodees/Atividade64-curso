package principal;


import Model.Circle;
import Model.Rectangle;
import Model.Shape;
import enums.entities.Color;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        List<Shape> shapes = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        System.out.print("Você deseja inserir quantos formartos? ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.println ("Shape #" + i + " data: ");
            System.out.print("Rectangle or Circle (r/c)?");
            char ch =  sc.next().charAt(0);
                System.out.println("Color (BLACK/BLUE/RED) ");
                Color color = Color.valueOf(sc.next());

                if(ch == 'r') {
                System.out.print("Width: ");
                double width = sc.nextDouble();
                System.out.print("Height: ");
                double height = sc.nextDouble();

                shapes.add(new Rectangle(color,width, height));

            }
            else if(ch == 'c') {

                System.out.print("Radius: ");
                double radius = sc.nextDouble();

                shapes.add(new Circle(color,radius));

            }
        }
        System.out.println();
        System.out.println("SHAPE AREAS: ");
        for (Shape s : shapes) {
            System.out.println(String.format("%.2f", s.area()));
        }

    }
}