package icc.pap.u3.aplicacion1;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.Timer;

public class Ventana extends JFrame {

    private final Pista pista;
    private final JPanel lienzo;
    private final JLabel estado;
    private static final int IZQ = 65;
    private static final int ALTO = 55;

    public Ventana(Pista pista) {
        super("Carrera de Hilos - Clic para Acelerar");
        this.pista = pista;
        estado = new JLabel("Clic en un bus para acelerar");

        lienzo = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                dibujar(g, pista.vista());
            }
        };

        lienzo.setBackground(Color.WHITE);
        lienzo.setPreferredSize(new Dimension(IZQ + pista.meta() + 65, 300));

        // *** CLICK EN EL BUS = ACELERAR ***
        lienzo.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                String nombre = pista.corredorEnY(e.getY());
                if (nombre != null) {
                    pista.acelerar(nombre);
                    estado.setText("Aceleracion activada / cambiada en: " + nombre);
                    lienzo.repaint();
                }
            }
        });

        add(new JScrollPane(lienzo), BorderLayout.CENTER);

        JPanel controles = new JPanel();
        for (String name : new String[] { "A", "B" }) {
            JButton btnClonar = new JButton("Clonar " + name);
            btnClonar.addActionListener(e -> pista.clonar(name));
            controles.add(btnClonar);
        }
        controles.add(estado);
        add(controles, BorderLayout.SOUTH);

        Timer refresco = new Timer(30, null);
        refresco.addActionListener(e -> {
            Pista.Vista vista = pista.vista();
            int altura = Math.max(300, 45 + vista.corredores().size() * ALTO);
            if (lienzo.getPreferredSize().height != altura) {
                lienzo.setPreferredSize(new Dimension(IZQ + pista.meta() + 65, altura));
                lienzo.revalidate();
            }
            lienzo.repaint();
            if (vista.ganador() != null) {
                estado.setText("Ganador: " + vista.ganador());
                refresco.stop();
            }
        });
        refresco.start();

        JButton btnReiniciar = new JButton("Reiniciar");
        btnReiniciar.addActionListener(e -> {
            pista.reiniciar();
            estado.setText("En carrera.. Clic en un bus para acelerar");
            refresco.restart();
            lienzo.repaint();
        });
        controles.add(btnReiniciar);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
    }

    private void dibujar(Graphics g, Pista.Vista vista) {
        int metaX = IZQ + pista.meta();
        g.setColor(Color.BLACK);
        g.drawString("META", metaX - 15, 18);
        g.setColor(Color.LIGHT_GRAY);
        g.drawLine(metaX, 25, metaX, lienzo.getHeight());

        int y = 35;
        for (Pista.Estado c : vista.corredores()) {
            g.setColor(Color.DARK_GRAY);
            g.drawString(c.nombre(), 8, y + 19);

            // YA NO SE PINTA EL CARRIL NI SALE TEXTO, aunque tenga aceleracion

            g.setColor(Color.LIGHT_GRAY);
            g.drawLine(IZQ, y + 35, metaX, y + 35);

            dibujarBus(g, IZQ + c.x(), y, c.color());
            y += ALTO;
        }
    }

    private void dibujarBus(Graphics g, int x, int y, Color color) {
        int ancho = Pista.LADO * 2;
        int alto = Pista.LADO;
        int altoCuerpo = alto - 8;

        // YA NO SE DIBUJAN LLAMAS

        g.setColor(color);
        g.fillRoundRect(x, y, ancho, altoCuerpo, 12, 12);
        g.setColor(Color.BLACK);
        g.drawRoundRect(x, y, ancho, altoCuerpo, 12, 12);
        g.setColor(color);
        g.fillRect(x + ancho - 12, y + 5, 12, altoCuerpo - 5);

        g.setColor(Color.WHITE);
        g.fillRect(x + ancho - 20, y + 5, 14, 14);
        g.fillRect(x + 8, y + 5, 14, 14);
        g.fillRect(x + 26, y + 5, 14, 14);
        g.fillRect(x + 44, y + 5, 14, 14);

        g.setColor(Color.BLACK);
        g.drawRect(x + ancho - 20, y + 5, 14, 14);
        g.drawRect(x + 8, y + 5, 14, 14);
        g.drawRect(x + 26, y + 5, 14, 14);
        g.drawRect(x + 44, y + 5, 14, 14);

        g.setColor(Color.YELLOW);
        g.fillOval(x + ancho - 5, y + altoCuerpo - 10, 6, 6);
        g.setColor(Color.RED);
        g.fillOval(x - 1, y + altoCuerpo - 10, 6, 6);

        g.setColor(Color.BLACK);
        g.fillOval(x + 12, y + altoCuerpo - 4, 14, 14);
        g.fillOval(x + ancho - 26, y + altoCuerpo - 4, 14, 14);
        g.setColor(Color.LIGHT_GRAY);
        g.fillOval(x + 16, y + altoCuerpo, 6, 6);
        g.fillOval(x + ancho - 22, y + altoCuerpo, 6, 6);
    }
}