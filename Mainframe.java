import javax.swing.*;
import java.awt.*;

public class Mainframe extends JFrame{

    private CardLayout cardLayout;
    private JPanel mainPanel;
    private GamePanel gamePanel;

    public Mainframe() {
         setTitle("Tic Tac Toe - Game");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 800);
        setResizable(false);
        setLocationRelativeTo(null);
        setIconImage(createIcon());

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        mainPanel.setBackground(new Color(45, 45, 48));

        MenuPanel menuPanel = new MenuPanel(this);
        gamePanel = new GamePanel(this);

        mainPanel.add(menuPanel, "Menu");
        mainPanel.add(gamePanel, "Game");

        add(mainPanel);
        setVisible(true);
    }
    
    private Image createIcon() {
        ImageIcon icon = new ImageIcon();
        return icon.getImage();
    }
    
    public void showGamePanel(int game_id) {
        gamePanel.setGameId(game_id);
        cardLayout.show(mainPanel, "Game");
    }

    public void showMenuPanel() {
        cardLayout.show(mainPanel, "Menu");
    }
}
