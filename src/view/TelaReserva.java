package view;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;

import controle.SistemaControle;
import modelo.Produto;
import modelo.Transporte;

public class TelaReserva extends JFrame {
    private static final long serialVersionUID = 1L;

    private SistemaControle sistema;
    private JComboBox<String> comboProdutos;
    private JComboBox<String> comboTransportes;
    private JButton btnReservar;

    public TelaReserva(SistemaControle sistema) {
        this.sistema = sistema;

        // 🌙 Cores principais
        Color bgColor = new Color(245, 247, 250);
        Color accentColor = new Color(52, 152, 219); // azul moderno
        Color buttonHover = new Color(41, 128, 185);
        Color textColor = new Color(44, 62, 80);

        // 🪟 Configurações da janela
        setTitle("💼 Sistema de Reserva");
        setSize(450, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(bgColor);
        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // 🏷️ Título
        JLabel titulo = new JLabel("Reserva de Produtos", JLabel.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titulo.setForeground(textColor);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        add(titulo, gbc);

        // 🔹 Label e combo de produtos
        gbc.gridwidth = 1;
        gbc.gridy++;
        add(label("Produto:", textColor), gbc);

        comboProdutos = new JComboBox<>();
        comboProdutos.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        comboProdutos.setBackground(Color.WHITE);
        comboProdutos.setBorder(new RoundedBorder(10));
        for (Produto p : sistema.getProdutos()) comboProdutos.addItem(p.getNome());
        gbc.gridx = 1;
        add(comboProdutos, gbc);

        // 🔹 Label e combo de transportes
        gbc.gridx = 0;
        gbc.gridy++;
        add(label("Transporte:", textColor), gbc);

        comboTransportes = new JComboBox<>();
        comboTransportes.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        comboTransportes.setBackground(Color.WHITE);
        comboTransportes.setBorder(new RoundedBorder(10));
        for (Transporte t : sistema.getTransportes())
            comboTransportes.addItem(t.getOrigem() + " → " + t.getDestino());
        gbc.gridx = 1;
        add(comboTransportes, gbc);

        // 🔹 Botão estilizado
        gbc.gridy++;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        btnReservar = new JButton("Realizar Reserva");
        btnReservar.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btnReservar.setBackground(accentColor);
        btnReservar.setForeground(Color.WHITE);
        btnReservar.setFocusPainted(false);
        btnReservar.setBorder(new RoundedBorder(12));
        btnReservar.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // efeito hover ✨
        btnReservar.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btnReservar.setBackground(buttonHover);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                btnReservar.setBackground(accentColor);
            }
        });

        // ação do botão
        btnReservar.addActionListener(e -> {
            String produto = (String) comboProdutos.getSelectedItem();
            String transporte = (String) comboTransportes.getSelectedItem();
            JOptionPane.showMessageDialog(TelaReserva.this,
                "✅ Reserva de " + produto + " via " + transporte + " realizada com sucesso!",
                "Confirmação",
                JOptionPane.INFORMATION_MESSAGE);
        });

        add(btnReservar, gbc);

        setVisible(true);
    }

    // 🔸 Método para criar labels estilizadas
    private JLabel label(String texto, Color cor) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        lbl.setForeground(cor);
        return lbl;
    }

    // 🔸 Classe interna para bordas arredondadas
    private static class RoundedBorder extends AbstractBorder {
        private int radius;
        RoundedBorder(int radius) {
            this.radius = radius;
        }
        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            g.setColor(new Color(200, 200, 200));
            g.drawRoundRect(x, y, width - 1, height - 1, radius, radius);
        }
        @Override
        public Insets getBorderInsets(Component c) {
            return new Insets(4, 8, 4, 8);
        }
        @Override
        public Insets getBorderInsets(Component c, Insets insets) {
            insets.left = insets.right = 8;
            insets.top = insets.bottom = 4;
            return insets;
        }
    }
}
