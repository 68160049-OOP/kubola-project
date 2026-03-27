import javax.swing.*;

class ChallengeMode extends WordGame {
    public ChallengeMode(LanguageManager lang) {
        super(lang);
        this.gameName = "Challenge Mode";
    }

    @Override
    void displayHeader() {
        JOptionPane.showMessageDialog(null, "🔥 CHALLENGE MODE 🔥\nRules: 15 Questions | 1 Life ONLY!", "Warning", JOptionPane.WARNING_MESSAGE);
    }

    @Override
    public void startGame() {
        // ตอนนี้เรียกได้แล้วเพราะคลาสแม่มี playProcess(int, int) แล้ว
        playProcess(15, 1);
    }
}