import java.util.*;

abstract class Question {
    private int id;
    private String text;
    private int points;

    public Question(int id, String text, int points) {
        this.id = id;
        setText(text);
        setPoints(points);
    }

    public int getId() { return id; }
    public String getText() { return text; }
    public int getPoints() { return points; }

    public void setText(String text) {
        if (text == null || text.trim().isEmpty()) {
            throw new IllegalArgumentException("Question text cannot be empty!");
        }
        this.text = text;
    }

    public void setPoints(int points) {
        if (points <= 0) {
            throw new IllegalArgumentException("Points must be positive!");
        }
        this.points = points;
    }

    public abstract void display();
    public abstract boolean checkAnswer(String answer);
    public abstract String toFileString();
}