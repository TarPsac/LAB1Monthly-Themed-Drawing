import java.awt.Color;

public class Main {
    public static void main(String[] args) {
        Turtle deekubwairoon = new Turtle();
        deekubwairoon.speed(0);

        Firework(deekubwairoon, 0, 40, 110, 24, new Color(255, 50, 80), new Color(255, 215, 0));
        Firework(deekubwairoon, -135, 95, 75, 18, new Color(0, 200, 255), new Color(130, 80, 255));
        Firework(deekubwairoon, 130, 85, 80, 20, new Color(255, 140, 0), new Color(255, 60, 180));
        Firework(deekubwairoon, -100, -75, 65, 16, new Color(50, 220, 100), new Color(255, 240, 50));
        Firework(deekubwairoon, 115, -70, 70, 18, new Color(180, 60, 255), new Color(0, 230, 200));
        deekubwairoon.hide();
    }

    static void Firework(Turtle t, double cx, double cy, double radius, int rays, Color c1, Color c2) {
        double angleStep = 360.0 / rays;

        for (int i = 0; i < rays; i++) {
            double angle = i * angleStep;
            double len = (i % 2 == 0) ? radius : radius * 0.65;
            t.up();
            t.setPosition(cx, cy);
            t.setDirection(angle);
            t.penColor(c2);
            t.width(3);
            t.down();
            t.forward(len * 0.45);
            t.penColor(c1);
            t.width(2);
            t.forward(len * 0.55);
            if (i % 2 == 0) {
                t.left(150);
                t.forward(10);
                t.backward(10);
                t.right(300);
                t.forward(10);
                t.backward(10);
            }
            t.up();
        }
    }
}