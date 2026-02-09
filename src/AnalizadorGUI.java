import java.awt.*;
import java.io.StringReader;
import javax.swing.*;

public class AnalizadorGUI extends JFrame {

    private JTextArea entrada;
    private JTextArea salida;

    public AnalizadorGUI() {
        setTitle("Analizador Léxico - JFLEX");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        Font fuente = new Font("Segoe UI", Font.PLAIN, 14);

        JLabel titulo = new JLabel("Analizador Léxico con JFLEX", JLabel.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titulo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        entrada = new JTextArea();
        entrada.setFont(fuente);

        salida = new JTextArea();
        salida.setFont(fuente);
        salida.setEditable(false);
        salida.setBackground(new Color(245, 245, 245));

        JButton analizar = new JButton("Analizar");
        analizar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        analizar.setBackground(new Color(66, 133, 244));
        analizar.setForeground(Color.WHITE);
        analizar.setFocusPainted(false);

        analizar.addActionListener(e -> analizarCodigo());

        JPanel panelEntrada = new JPanel(new BorderLayout());
        panelEntrada.add(new JLabel(" Código Fuente:"), BorderLayout.NORTH);
        panelEntrada.add(new JScrollPane(entrada), BorderLayout.CENTER);

        JPanel panelSalida = new JPanel(new BorderLayout());
        panelSalida.add(new JLabel(" Tokens Generados:"), BorderLayout.NORTH);
        panelSalida.add(new JScrollPane(salida), BorderLayout.CENTER);

        JPanel panelCentro = new JPanel(new GridLayout(2, 1, 10, 10));
        panelCentro.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panelCentro.add(panelEntrada);
        panelCentro.add(panelSalida);

        JPanel panelBoton = new JPanel();
        panelBoton.add(analizar);

        setLayout(new BorderLayout());
        add(titulo, BorderLayout.NORTH);
        add(panelCentro, BorderLayout.CENTER);
        add(panelBoton, BorderLayout.SOUTH);
    }

    private void analizarCodigo() {
        salida.setText("");
        try {
            Lexer lexer = new Lexer(new StringReader(entrada.getText()));
            String token;
            while ((token = lexer.yylex()) != null) {
                salida.append(token + "\n");
            }
        } catch (Exception ex) {
            salida.setText("Error al analizar el código.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AnalizadorGUI().setVisible(true));
    }
}
