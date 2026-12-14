import javax.swing.*;
import java.util.Objects;
import java.util.prefs.Preferences;

public class Main {
    private final JFrame frame;
    private final Field field;
    private final int WIDTH = 400;
    private final int HEIGHT = 400;
    private final int SIZE = 20;
    private Preferences prefs =
            Preferences.userNodeForPackage(Main.class);
    private int highscore = prefs.getInt("highscore", 0);

    public Main() {
        frame = new JFrame("Snake");
        ImageIcon icon = new ImageIcon(
                Objects.requireNonNull(Main.class.getResource("/snake_icon.png"))
        );
        frame.setIconImage(icon.getImage());

        field = new Field(WIDTH, HEIGHT, SIZE);

        field.setOnGameOver(() -> {
            int score = field.getPoints();
            if(score > highscore) {
                highscore = score;
                prefs.putInt("highscore", highscore);
            }
            JOptionPane.showMessageDialog(
                    frame,
                    "Game Over!\n"
                            + "Apples eaten: " + score
                            + "\nHighscore: " + highscore
            );
            field.startGame();
        });

        field.setOnExit(() -> {
            int result = JOptionPane.showConfirmDialog(
                    frame,
                    "Do you really want to quit the game?",
                    "Quit Game",
                    JOptionPane.YES_NO_OPTION
            );
            if (result == JOptionPane.YES_OPTION) {
                System.exit(0);
            }else{
                field.resumeGame();
            }
        });

        frame.add(field);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::new);
    }
}
