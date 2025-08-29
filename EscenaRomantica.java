import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Random;

public class EscenaRomantica extends JPanel {

    private ArrayList<Corazon> corazones = new ArrayList<>();
    private Random rand = new Random();

    public EscenaRomantica() {
        // Crear corazones aleatorios
        for (int i = 0; i < 20; i++) {
            corazones.add(new Corazon(rand.nextInt(800), 400 + rand.nextInt(200),
                    rand.nextBoolean() ? Color.MAGENTA : Color.BLACK));
        }

        // Timer para animación
        Timer timer = new Timer(30, e -> {
            for (Corazon c : corazones) {
                c.y -= 1; // suben
                if (c.y < -20) { // reaparecen abajo
                    c.y = 600;
                    c.x = rand.nextInt(800);
                }
            }
            repaint();
        });
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        // Fondo: cielo
        g2.setColor(new Color(135, 206, 235)); // azul cielo
        g2.fillRect(0, 0, getWidth(), getHeight());

        // Campo verde
        g2.setColor(new Color(34, 139, 34));
        g2.fillRect(0, getHeight() / 2, getWidth(), getHeight() / 2);

        // Dibujar corazones
        for (Corazon c : corazones) {
            g2.setColor(c.color);
            dibujarCorazon(g2, c.x, c.y, 15);
        }

        // Dibujar personajes (siluetas simples)
        g2.setColor(Color.BLACK);

        // Personaje 1
        g2.fillOval(300, 250, 40, 40); // cabeza
        g2.fillRect(315, 290, 10, 70); // cuerpo
        g2.drawLine(315, 290, 280, 340); // brazo izquierdo
        g2.drawLine(325, 290, 350, 320); // brazo derecho (tomando mano)
        g2.drawLine(315, 360, 300, 420); // pierna izquierda
        g2.drawLine(325, 360, 340, 420); // pierna derecha

        // Personaje 2
        g2.fillOval(360, 250, 40, 40); // cabeza
        g2.fillRect(375, 290, 10, 70); // cuerpo
        g2.drawLine(375, 290, 400, 340); // brazo derecho
        g2.drawLine(385, 290, 350, 320); // brazo izquierdo (tomando mano)
        g2.drawLine(375, 360, 360, 420); // pierna izquierda
        g2.drawLine(385, 360, 400, 420); // pierna derecha

        // Texto
        g2.setFont(new Font("Serif", Font.BOLD, 36));
        g2.setColor(new Color(128, 0, 128)); // morado
        g2.drawString("Tú y yo por siempre mi Bet", 180, 100);
    }

    // Método para dibujar un corazón en una posición dada
    private void dibujarCorazon(Graphics2D g2, int x, int y, int size) {
        int[] triangleX = {x, x + size, x - size};
        int[] triangleY = {y, y + size, y + size};
        g2.fillOval(x - size, y - size, size, size);
        g2.fillOval(x, y - size, size, size);
        g2.fillPolygon(triangleX, triangleY, 3);
    }

    // Clase interna para representar corazones
    private static class Corazon {
        int x, y;
        Color color;
        Corazon(int x, int y, Color color) {
            this.x = x;
            this.y = y;
            this.color = color;
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Escena Romántica");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);
        frame.add(new EscenaRomantica());
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
