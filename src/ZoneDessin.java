import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import javax.swing.*;

public class ZoneDessin extends JPanel implements MouseListener, MouseMotionListener {
    BufferedImage image = new BufferedImage(760, 460, BufferedImage.TYPE_INT_RGB);
    Color couleur = Color.BLACK;
    String outil = "Crayon";
    int taille = 2;
    private int x1, y1, x2, y2;
    private boolean dessin = false;

    public ZoneDessin() {
        setPreferredSize(new Dimension(760, 460));
        setBackground(Color.WHITE);
        effacer();
        addMouseListener(this);
        addMouseMotionListener(this);
    }

    public void effacer() {
        Graphics g = image.getGraphics();
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, image.getWidth(), image.getHeight());
        g.dispose();
        repaint();
    }

    // L'image garde le dessin même quand la fenêtre est redessinée.
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(image, 0, 0, this);
        if (dessin && !dessinLibre()) {
            Graphics2D g2 = (Graphics2D) g.create();
            tracer(g2, x1, y1, x2, y2);
            g2.dispose();
        }
    }

    private boolean dessinLibre() {
        return outil.equals("Crayon") || outil.equals("Gomme");
    }

    private void tracer(Graphics2D g, int a, int b, int c, int d) {
        g.setColor(couleur);
        g.setStroke(new BasicStroke(taille, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        if (outil.equals("Gomme")) {
            g.setColor(Color.WHITE);
            g.setStroke(new BasicStroke(taille + 10, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        }
        if (outil.equals("Rectangle")) {
            g.drawRect(Math.min(a, c), Math.min(b, d), Math.abs(c-a), Math.abs(d-b));
        } else if (outil.equals("Cercle")) {
            int diametre = Math.min(Math.abs(c-a), Math.abs(d-b));
            int x = c < a ? a - diametre : a;
            int y = d < b ? b - diametre : b;
            g.drawOval(x, y, diametre, diametre);
        } else {
            g.drawLine(a, b, c, d);
        }
    }

    private void ajouterTrace(int a, int b, int c, int d) {
        Graphics2D g = image.createGraphics();
        tracer(g, a, b, c, d);
        g.dispose();
    }

    public void mousePressed(MouseEvent e) {
        if (e.getButton() != MouseEvent.BUTTON1) return;
        x1 = x2 = e.getX();
        y1 = y2 = e.getY();
        dessin = true;
        if (dessinLibre()) ajouterTrace(x1, y1, x1, y1);
        repaint();
    }

    public void mouseDragged(MouseEvent e) {
        if (!dessin) return;
        x2 = e.getX();
        y2 = e.getY();
        if (dessinLibre()) {
            ajouterTrace(x1, y1, x2, y2);
            x1 = x2;
            y1 = y2;
        }
        repaint();
    }

    public void mouseReleased(MouseEvent e) {
        if (!dessin || e.getButton() != MouseEvent.BUTTON1) return;
        ajouterTrace(x1, y1, e.getX(), e.getY());
        dessin = false;
        repaint();
    }

    public void mouseClicked(MouseEvent e) { }
    public void mouseEntered(MouseEvent e) { }
    public void mouseExited(MouseEvent e) { }
    public void mouseMoved(MouseEvent e) { }
}
