class TrueFalse extends Question {
    private boolean correctAnswer;

    public TrueFalse(int id, String text, int points, boolean correctAnswer) {
        super(id, text, points);
        this.correctAnswer = correctAnswer;
    }

    @Override
    public void display() {
        System.out.println("\n[" + getId() + "] " + getText() + " (" + getPoints() + " points)");
        System.out.println("   1. True");
        System.out.println("   2. False");
    }

    @Override
    public boolean checkAnswer(String answer) {
        if (answer.equalsIgnoreCase("true") || answer.equals("1")) {
            return correctAnswer == true;
        } else if (answer.equalsIgnoreCase("false") || answer.equals("2")) {
            return correctAnswer == false;
        }
        return false;
    }

    @Override
    public String toFileString() {
        return "TF|" + getId() + "|" + getText() + "|" + getPoints() + "|" + correctAnswer;
    }
}