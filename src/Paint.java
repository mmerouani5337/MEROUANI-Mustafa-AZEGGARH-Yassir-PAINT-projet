import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.io.*;
import javax.imageio.ImageIO;

public class Paint extends JFrame implements ActionListener {
    private ZoneDessin zone = new ZoneDessin();
    private JComboBox<String> outils = new JComboBox<String>(new String[] {
        "Crayon", "Gomme", "Ligne", "Rectangle", "Cercle"
    });
    private JComboBox<Integer> tailles = new JComboBox<Integer>(new Integer[] {2, 5, 10});
    private JButton couleur = new JButton("Couleur");
    private JButton effacer = new JButton("Tout effacer");
    private JButton enregistrer = new JButton("Enregistrer");

    public Paint() {
        setTitle("Mini Paint");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel barre = new JPanel();
        barre.add(new JLabel("Outil :"));
        barre.add(outils);
        barre.add(new JLabel("Taille :"));
        barre.add(tailles);
        barre.add(couleur);
        barre.add(effacer);
        barre.add(enregistrer);

        outils.addActionListener(this);
        tailles.addActionListener(this);
        couleur.addActionListener(this);
        effacer.addActionListener(this);
        enregistrer.addActionListener(this);

        add(barre, BorderLayout.NORTH);
        add(zone, BorderLayout.CENTER);
        add(new JLabel("  Utilisez la souris pour dessiner."), BorderLayout.SOUTH);
        pack();
        setResizable(false);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();
        if (source == outils) {
            zone.outil = (String) outils.getSelectedItem();
        } else if (source == tailles) {
            zone.taille = (Integer) tailles.getSelectedItem();
        } else if (source == couleur) {
            Color c = JColorChooser.showDialog(this, "Choisir une couleur", zone.couleur);
            if (c != null) {
                zone.couleur = c;
            }
        } else if (source == effacer) {
            zone.effacer();
        } else if (source == enregistrer) {
            sauvegarder();
        }
    }

    private void sauvegarder() {
        JFileChooser choix = new JFileChooser();
        choix.setSelectedFile(new File("dessin.png"));
        if (choix.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            File fichier = choix.getSelectedFile();
            if (!fichier.getName().toLowerCase().endsWith(".png")) {
                fichier = new File(fichier.getPath() + ".png");
            }
            if (fichier.exists() && JOptionPane.showConfirmDialog(this,
                    "Remplacer ce fichier ?", "Enregistrer", JOptionPane.YES_NO_OPTION)
                    != JOptionPane.YES_OPTION) {
                return;
            }
            try {
                ImageIO.write(zone.image, "png", fichier);
                JOptionPane.showMessageDialog(this, "Dessin enregistré !");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Impossible d'enregistrer le dessin.");
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new Paint();
            }
        });
    }
}
