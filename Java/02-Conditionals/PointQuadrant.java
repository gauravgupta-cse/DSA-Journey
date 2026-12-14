import java.util.Scanner;

public class PointQuadrant {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt(), y = sc.nextInt();
        if (x > 0 && y > 0) System.out.println("First quadrant");
        else if (x < 0 && y > 0) System.out.println("Second quadrant");
        else if (x < 0 && y < 0) System.out.println("Third quadrant");
        else if (x > 0 && y < 0) System.out.println("Fourth quadrant");
        else if (x == 0 && y == 0) System.out.println("Origin");
        else if (x == 0) System.out.println("Y-axis");
        else System.out.println("X-axis");
        sc.close();
    }
}
