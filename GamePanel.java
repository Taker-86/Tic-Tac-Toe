import javax.swing.*;
import java.awt.*;
import java.io.*;

public class GamePanel extends JPanel {

    private static char currentPlayer;
    private static char[] gameField;
    private static JButton[] buttons;
    private static JLabel scoreLabelX, scoreLabelO, gameLabelID;
    private static int PlayerXScore = 0;
    private static int PlayerOScore = 0;
    private static boolean Game = false;
    private int game_id;

    public GamePanel (Mainframe frame) {

        char[] Field = {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '};

        gameField = Field;
        buttons = new JButton[9];
        currentPlayer = 'X'; // Standard-Wert

        setLayout(new BorderLayout());
        initializeUI(frame, Field, PlayerXScore, PlayerOScore);

    }
    private void initializeUI(Mainframe frame, char[] Field, int PlayerXScore, int PlayerOScore) {

        removeAll(); // Alle vorhandenen Komponenten entfernen
        createGameFrame(Field, PlayerXScore, PlayerOScore, frame, game_id);
        revalidate(); // Layout neu berechnen
        repaint(); // Panel neu zeichnen

    }
    public void createGameFrame(char[] Field, int PlayerXScore, int PlayerOScore, Mainframe frame, int id) {
        setBackground(new Color(45, 45, 48));

        JPanel UpLine = new JPanel();
        UpLine.setLayout(new GridLayout(1, 3, 20, 0));
        UpLine.setBackground(new Color(30, 30, 35));
        UpLine.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        scoreLabelX = new JLabel("X: " + PlayerXScore);
        scoreLabelX.setFont(new Font("Arial", Font.BOLD, 24));
        scoreLabelX.setForeground(new Color(0, 200, 255));
        scoreLabelX.setHorizontalAlignment(SwingConstants.CENTER);
        UpLine.add(scoreLabelX);

        this.game_id = id;
        gameLabelID = new JLabel(String.valueOf(id));
        gameLabelID.setFont(new Font("Arial", Font.BOLD, 24));
        gameLabelID.setForeground(new Color(0, 200, 255));
        gameLabelID.setHorizontalAlignment(SwingConstants.CENTER);
        UpLine.add(gameLabelID);
/*
        JButton Start = new JButton("Start Game");
        Start.setFont(new Font("Arial", Font.BOLD, 16));
        Start.setBackground(new Color(100, 200, 50));
        Start.setForeground(Color.WHITE);
        Start.setFocusPainted(false);
        Start.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
        Start.addActionListener(e -> {
            this.StartGame(Field, PlayerXScore, PlayerOScore);
        });
        Start.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                Start.setBackground(new Color(120, 220, 70));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                Start.setBackground(new Color(100, 200, 50));
            }
        });
        UpLine.add(Start);
*/
        scoreLabelO = new JLabel("O: " + PlayerOScore);
        scoreLabelO.setFont(new Font("Arial", Font.BOLD, 24));
        scoreLabelO.setForeground(new Color(255, 150, 0));
        scoreLabelO.setHorizontalAlignment(SwingConstants.CENTER);
        UpLine.add(scoreLabelO);

        this.add(UpLine, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(1, 1));
        buttonPanel.setBackground(new Color(45, 45, 48));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JButton backButton = new JButton("← Back to Menu");
        backButton.setFont(new Font("Arial", Font.BOLD, 14));
        backButton.setBackground(new Color(200, 50, 50));
        backButton.setForeground(Color.WHITE);
        backButton.setFocusPainted(false);
        backButton.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
        backButton.addActionListener(e -> {
            frame.showMenuPanel();
        });
        backButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                backButton.setBackground(new Color(220, 70, 70));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                backButton.setBackground(new Color(200, 50, 50));
            }
        });
        buttonPanel.add(backButton);
        this.add(buttonPanel, BorderLayout.SOUTH);

        // JPanel mit GridLayout und Abstand zum Rand
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridLayout(3, 3, 15, 15));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        mainPanel.setBackground(new Color(45, 45, 48));

        this.add(mainPanel, BorderLayout.CENTER);

        createGameButton(mainPanel, Field[0], 0);
        createGameButton(mainPanel, Field[1], 1);
        createGameButton(mainPanel, Field[2], 2);
        createGameButton(mainPanel, Field[3], 3);
        createGameButton(mainPanel, Field[4], 4);
        createGameButton(mainPanel, Field[5], 5);
        createGameButton(mainPanel, Field[6], 6);
        createGameButton(mainPanel, Field[7], 7);
        createGameButton(mainPanel, Field[8], 8);
    }

    private void createGameButton(JPanel panel, char fieldValue, int index) {
        JButton button = new JButton(String.valueOf(fieldValue));
        button.setFont(new Font("Arial", Font.BOLD, 32));
        button.setBackground(new Color(60, 60, 65));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(new Color(100, 100, 110), 3));
        button.addActionListener(e -> makeMove(index));
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(80, 80, 90));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(60, 60, 65));
            }
        });
        buttons[index] = button;
        panel.add(button);
    }

    public void StartGame(char[] Field, int PlayerXScore, int PlayerOScore) {
        JOptionPane.showMessageDialog(null, "Spiel gestartet!", "OK", JOptionPane.INFORMATION_MESSAGE);
        // Zufällig entscheiden welcher Spieler anfängt
        if (Math.random() < 0.5) {
            currentPlayer = 'X';
            JOptionPane.showMessageDialog(null, "Spieler X beginnt!", "Startspieler", JOptionPane.INFORMATION_MESSAGE);
        } else {
            currentPlayer = 'O';
            JOptionPane.showMessageDialog(null, "Spieler O beginnt!", "Startspieler", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    public void makeMove(int position) {

        if (gameField[position] == ' ') {
            gameField[position] = currentPlayer;
            buttons[position].setText(String.valueOf(currentPlayer));

            //Check if player wins
            this.checkGameStatus();
            if (!Game){
                // Zum nächsten Spieler wechseln
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }else{
                Game = false;
            }
        }

    }

    public void checkGameStatus() {
        // Hier könnten Sie Gewinnbedingungen prüfen
        if (gameField[0] == gameField[3] && gameField[3] == gameField[6] && gameField[0] != ' ') {
            updateScore();
            return;
        } else if (gameField[1] == gameField[4] && gameField[4] == gameField[7] && gameField[1] != ' ') {
            updateScore();
            return;
        } else if (gameField[2] == gameField[5] && gameField[5] == gameField[8] && gameField[2] != ' ') {
            updateScore();
            return;
        } else if (gameField[0] == gameField[1] && gameField[1] == gameField[2] && gameField[0] != ' ') {
            updateScore();
            return;
        } else if (gameField[3] == gameField[4] && gameField[4] == gameField[5] && gameField[3] != ' ') {
            updateScore();
            return;
        } else if (gameField[6] == gameField[7] && gameField[7] == gameField[8] && gameField[6] != ' ') {
            updateScore();
            return;
        } else if (gameField[0] == gameField[4] && gameField[4] == gameField[8] && gameField[0] != ' ') {
            updateScore();
            return;
        } else if (gameField[2] == gameField[4] && gameField[4] == gameField[6] && gameField[2] != ' ') {
            updateScore();
            return;
        }

        boolean isFull = true;
        for (char c : gameField) {
            if (c == ' ') {
                isFull = false;
                break;
            }
        }

        if (isFull) {
            JOptionPane.showMessageDialog(null, "Spiel beendet!", "Game Over", JOptionPane.INFORMATION_MESSAGE);
            resetGame();
        }

    }

    public void updateScore() {
        if (currentPlayer == 'X') {
            PlayerXScore++;
            scoreLabelX.setText("X: " + PlayerXScore);
            Game = false;

        } else {
            PlayerOScore++;
            scoreLabelO.setText("O: " + PlayerOScore);
            Game = false;
        }
        saveScores();
        JOptionPane.showMessageDialog(null, "Spieler " + currentPlayer + " gewinnt!", "Gewonnen!", JOptionPane.INFORMATION_MESSAGE);
        resetGame();
    }

    public void resetGame() {
        Game = true;
        if (currentPlayer == 'X') {
            currentPlayer = 'O';
        } else {
            currentPlayer = 'X';
        }
        gameField = new char[]{' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '};
        for (int i = 0; i < 9; i++) {
            buttons[i].setText(" ");
        }
    }

    public void setGameId(int id) {
        this.game_id = id;
        if (gameLabelID != null) {
            gameLabelID.setText(String.valueOf(id));
        }
        File scoreFile = new File(this.game_id + ".txt");

        try {
            if (scoreFile.exists()) {
                // Datei existiert → lade die Scores (x und o aus dem file)
                loadScores();
            } else {
                // Datei existiert nicht → erstelle eine neue Datei mit den Scores 0:0
                scoreFile.createNewFile();
                PlayerXScore = 0;
                PlayerOScore = 0;
                scoreLabelX.setText("X: " + PlayerXScore);
                scoreLabelO.setText("O: " + PlayerOScore);
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Fehler beim Erstellen der Datei", "Fehler", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void saveScores() { // Speichert den Stand nach jeder Runde im file mit der id
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(this.game_id + ".txt"));
            writer.write("X Score: " + PlayerXScore);
            writer.newLine();
            writer.write("O Score: " + PlayerOScore);
            writer.close();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Fehler beim Speichern der Scores", "Fehler", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    public void loadScores() { // liest die x und o werte aus dem dazugehörigen file heraus
        try {
            BufferedReader reader = new BufferedReader(new FileReader(this.game_id + ".txt"));

            String line;
            while ((line = reader.readLine()) != null) {
                if (line.startsWith("X Score: ")) {
                    PlayerXScore = Integer.parseInt(line.substring(9).trim());
                } else if (line.startsWith("O Score: ")) {
                    PlayerOScore = Integer.parseInt(line.substring(9).trim());
                }
            }
            reader.close();
            scoreLabelX.setText("X: " + PlayerXScore);
            scoreLabelO.setText("O: " + PlayerOScore);

        } catch (FileNotFoundException ex) {
            JOptionPane.showMessageDialog(null, "Datei nicht gefunden", "Fehler", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, "Fehler beim Lesen", "Fehler", JOptionPane.INFORMATION_MESSAGE);
        }
    }
}
