import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class MenuPanel extends JPanel{
    public MenuPanel(Mainframe frame) {
        setBackground(new Color(45, 45, 48));
        setLayout(new GridBagLayout());
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel title = new JLabel("Tic Tac Toe");
        title.setFont(new Font("Arial", Font.BOLD, 48));
        title.setForeground(new Color(0, 200, 255));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        add(title, gbc);

        JTextField game_id = new JTextField(4);
        game_id.setFont(new Font("Arial", Font.PLAIN, 16));
        game_id.setBackground(new Color(60, 60, 63));
        game_id.setForeground(Color.WHITE);
        game_id.setCaretColor(Color.WHITE);
        game_id.setHorizontalAlignment(JTextField.CENTER);
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(game_id, gbc);

        JButton startButton = new JButton("Start Game");
        startButton.setFont(new Font("Arial", Font.BOLD, 16));
        startButton.setBackground(new Color(0, 200, 100));
        startButton.setForeground(Color.WHITE);
        startButton.setFocusPainted(false);
        startButton.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
        startButton.setPreferredSize(new Dimension(200, 50));
        startButton.addActionListener(e -> {
            if (!game_id.getText().isEmpty()) {
                try {
                    int game_id_int = Integer.parseInt(game_id.getText());
                    frame.showGamePanel(game_id_int);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Bitte geben Sie eine gültige Zahl ein!", "Fehler", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Bitte geben Sie eine Game-ID ein!", "Fehler", JOptionPane.ERROR_MESSAGE);
            }
        });
        startButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                startButton.setBackground(new Color(0, 220, 120));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                startButton.setBackground(new Color(0, 200, 100));
            }
        });
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        add(startButton, gbc);


    }
}
