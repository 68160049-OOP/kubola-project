abstract class GameEngine {
    protected String gameName;
    public GameEngine(String name) { this.gameName = name; }
    abstract void displayHeader();
}