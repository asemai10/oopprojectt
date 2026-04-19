class ShortAnswer extends Question {
    private String correctAnswer;

    public ShortAnswer(int id, String text, int points, String correctAnswer) {
        super(id, text, points);
        if (correctAnswer == null || correctAnswer.trim().isEmpty()) {
            throw new IllegalArgumentException("Correct answer cannot be empty!");
        }
        this.correctAnswer = correctAnswer.toLowerCase();
    }

    @Override
    public void display() {
        System.out.println("\n[" + getId() + "] " + getText() + " (" + getPoints() + " points)");
        System.out.println("   (Short answer question)");
    }

    @Override
    public boolean checkAnswer(String answer) {
        if (answer == null) return false;
        return answer.toLowerCase().trim().equals(correctAnswer);
    }

    @Override
    public String toFileString() {
        return "SA|" + getId() + "|" + getText() + "|" + getPoints() + "|" + correctAnswer;
    }
}