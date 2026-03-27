import javax.swing.*;
import java.util.*;

class WordGame extends GameEngine implements Playable {
    protected LanguageManager langManager;
    protected int score = 0;
    protected static int highScore = 0;

    public WordGame(LanguageManager lang) {
        super("VocabMaster Normal Mode");
        this.langManager = lang;
    }

    @Override
    void displayHeader() {
        JOptionPane.showMessageDialog(null,
                "<html><body style='width: 200px; text-align: center;'>" +
                        "🎮 <b style='color: #2E86C1;'>Welcome to " + gameName + "</b><br><br>" +
                        "📂 Category: " + langManager.getCurrentLevel() + "<br>" +
                        "🏆 High Score: " + highScore + "<br>" +
                        "💖 Lives: 3 | Questions: 10</body></html>",
                "Game Start", JOptionPane.INFORMATION_MESSAGE);
    }

    public void startGame() { playProcess(10, 3); }

    protected void playProcess(int rounds, int lives) {
        int currentLives = lives;
        score = 0;

        // --- 📚 อัปเกรดคลังคำศัพท์ใหม่ (หมวดละ 15 คำ) ---
        String[][] animals = {
                {"Elephant", "Largest land animal"}, {"Giraffe", "Long-necked herbivore"}, {"Tiger", "Striped wild cat"},
                {"Lion", "King of the jungle"}, {"Rabbit", "Long-eared hopper"}, {"Zebra", "Striped horse-like animal"},
                {"Monkey", "Tree-climbing primate"}, {"Eagle", "Powerful bird of prey"}, {"Shark", "Large ocean predator"},
                {"Panda", "Bamboo-eating bear"}, {"Kangaroo", "Australian hopper"}, {"Penguin", "Flightless sea bird"},
                {"Wolf", "Wild forest dog"}, {"Dolphin", "Smart sea mammal"}, {"Crocodile", "Large water reptile"}
        };

        String[][] food = {
                {"Pizza", "Italian round dough"}, {"Sushi", "Japanese raw fish rice"}, {"Burger", "Meat patty in a bun"},
                {"Durian", "King of fruits (smelly)"}, {"Bread", "Baked flour loaf"}, {"Milk", "White dairy drink"},
                {"Egg", "Laid by chickens"}, {"Cake", "Sweet baked dessert"}, {"Apple", "Common red fruit"},
                {"Orange", "Round citrus fruit"}, {"Pasta", "Italian noodles"}, {"Chocolate", "Sweet cocoa treat"},
                {"Salad", "Mixed vegetables"}, {"Honey", "Sweet bee product"}, {"Coffee", "Caffeine morning drink"}
        };

        String[][] tech = {
                {"Computer", "Main data processor"}, {"Smartphone", "Portable touch device"}, {"Internet", "World wide web"},
                {"Software", "Set of programs"}, {"Keyboard", "Input typing device"}, {"Mouse", "Input pointing device"},
                {"Laptop", "Portable PC"}, {"Robot", "Automated machine"}, {"Camera", "Device for photos"},
                {"Battery", "Portable energy storage"}, {"Monitor", "Visual display unit"}, {"Processor", "Computer's brain"},
                {"Headphones", "Audio listening gear"}, {"Wi-Fi", "Wireless networking"}, {"Drone", "Flying remote device"}
        };

        List<String[]> gamePool = new ArrayList<>();
        String cat = langManager.getCurrentLevel();

        if (cat.equals("Animals")) gamePool.addAll(Arrays.asList(animals));
        else if (cat.equals("Food")) gamePool.addAll(Arrays.asList(food));
        else if (cat.equals("Technology")) gamePool.addAll(Arrays.asList(tech));
        else {
            gamePool.addAll(Arrays.asList(animals));
            gamePool.addAll(Arrays.asList(food));
            gamePool.addAll(Arrays.asList(tech));
        }

        Collections.shuffle(gamePool);
        int totalQuestions = Math.min(rounds, gamePool.size());

        for (int i = 0; i < totalQuestions; i++) {
            String[] currentWord = gamePool.get(i);
            String question = "<html><b style='color: #1F618D;'>Question " + (i + 1) + " of " + totalQuestions + "</b><br>" +
                    "Definition: <i style='color: #D35400;'>\"" + currentWord[1] + "\"</i></html>";
            String correctAns = currentWord[0];

            List<String> choices = new ArrayList<>();
            choices.add(correctAns);

            List<String[]> distractors = new ArrayList<>(gamePool);
            distractors.remove(currentWord);
            Collections.shuffle(distractors);

            // ✅ ใช้ Math.min ป้องกัน IndexOutOfBounds (กันเหนียวแม้เปลี่ยนคอมแล้ว)
            int numToFetch = Math.min(3, distractors.size());
            for (int j = 0; j < numToFetch; j++) {
                choices.add(distractors.get(j)[0]);
            }
            Collections.shuffle(choices);

            Object[] options = choices.toArray();
            int userChoice = JOptionPane.showOptionDialog(null, question,
                    "❤️ Lives: " + currentLives + " | Score: " + score,
                    JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[0]);

            if (userChoice == -1) return;

            if (choices.get(userChoice).equals(correctAns)) {
                score++;
                JOptionPane.showMessageDialog(null, "Correct! ✨");
            } else {
                currentLives--;
                JOptionPane.showMessageDialog(null, "Wrong! ❌\nCorrect: " + correctAns + "\nLives: " + currentLives);
                if (currentLives <= 0) {
                    JOptionPane.showMessageDialog(null, "GAME OVER! 💀");
                    break;
                }
            }
        }
        stopGame();
    }

    @Override
    public void stopGame() {
        if (score > highScore) highScore = score;
        JOptionPane.showMessageDialog(null, "Finish!\nScore: " + score + "\nHigh Score: " + highScore);
    }
}