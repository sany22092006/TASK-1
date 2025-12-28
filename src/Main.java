import javax.swing.*;
import java.awt.*;
import java.awt.geom.Ellipse2D;

class EllipseBorder {
    private int x;
    private int y;
    private int width;
    private int height;
    private Color borderColor;
    private float borderWidth;

    public EllipseBorder(int x, int y, int width, int height, Color borderColor, float borderWidth) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.borderColor = borderColor;
        this.borderWidth = borderWidth;
    }

    // Метод для рисования эллипса
    public void draw(Graphics2D g) {

        Color originalColor = g.getColor();
        Stroke originalStroke = g.getStroke();

        g.setColor(borderColor);
        g.setStroke(new BasicStroke(borderWidth));

        Ellipse2D ellipse = new Ellipse2D.Float(x, y, width, height);
        g.draw(ellipse);

        g.setColor(originalColor);
        g.setStroke(originalStroke);
    }
}

// Основной класс для отображения эллипсов
public class Main extends JPanel {

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        g2d.setColor(Color.WHITE);
        g2d.fillRect(0, 0, getWidth(), getHeight());

        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        // Черный эллипс
        EllipseBorder ellipse1 = new EllipseBorder(50, 50, 200, 100, Color.BLACK, 1.0f);
        ellipse1.draw(g2d);

        // Красный эллипс с толстой границей
        EllipseBorder ellipse2 = new EllipseBorder(100, 180, 150, 80, Color.RED, 3.0f);
        ellipse2.draw(g2d);

        // Синий КРУГ
        EllipseBorder circle = new EllipseBorder(280, 80, 120, 120, Color.BLUE, 2.0f);
        circle.draw(g2d);

        // Зеленый вертикальный эллипс
        EllipseBorder ellipse3 = new EllipseBorder(20, 300, 80, 150, Color.GREEN, 1.5f);
        ellipse3.draw(g2d);

        // Оранжевый большой эллипс
        EllipseBorder ellipse4 = new EllipseBorder(150, 280, 250, 100, Color.ORANGE, 2.5f);
        ellipse4.draw(g2d);

        g2d.setColor(Color.BLACK);
        g2d.setFont(new Font("Arial", Font.BOLD, 14));
    }

    public static void main(String[] args) {

        JFrame frame = new JFrame("5 различных эллипсов");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 600);

        Main panel = new Main();
        frame.add(panel);

        frame.setLocationRelativeTo(null);

        frame.setVisible(true);

        System.out.println("Нарисованы 5 эллипсов:");
        System.out.println("1. Черный стандартный эллипс: x=50, y=50, ширина=200, высота=100");
        System.out.println("2. Красный эллипс: x=100, y=180, ширина=150, высота=80, толщина=3px");
        System.out.println("3. Синий круг: x=280, y=80, диаметр=120, толщина=2px");
        System.out.println("4. Зеленый вертикальный эллипс: x=20, y=300, ширина=80, высота=150");
        System.out.println("5. Оранжевый большой эллипс: x=150, y=280, ширина=250, высота=100");
    }
}