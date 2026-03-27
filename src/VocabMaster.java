import javax.swing.*;

public class VocabMaster {
    public static void main(String[] args) {
        LanguageManager langSet = new LanguageManager();
        WordGame game;

        while (true) {
            // เพิ่มปุ่ม Challenge Mode ในหน้าเมนู
            String[] mainButtons = {"Start Game", "Challenge Mode", "Select Category", "Exit"};
            int mainChoice = JOptionPane.showOptionDialog(null,
                    "📱 VOCAB MASTER PRO 📱\n" +
                            "Category: " + langSet.getCurrentLevel() + "\n" +
                            "High Score: " + WordGame.highScore + " 🏆",
                    "Main Menu", JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, mainButtons, mainButtons[0]);

            if (mainChoice == 3 || mainChoice == -1) break;

            if (mainChoice == 0) {
                game = new WordGame(langSet);
                game.displayHeader();
                game.startGame();
            } else if (mainChoice == 1) {
                game = new ChallengeMode(langSet); // ใช้ Polymorphism
                game.displayHeader();
                game.startGame();
            } else if (mainChoice == 2) {
                String[] categories = {"General", "Animals", "Food", "Technology"};
                int catChoice = JOptionPane.showOptionDialog(null, "Select Category", "Settings",
                        JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, categories, categories[0]);
                if (catChoice != -1) langSet.setCurrentLevel(categories[catChoice]);
            }
        }
    }
}