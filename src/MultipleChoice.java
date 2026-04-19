class MultipleChoice extends Question {
    private String[] options;
    private int correctIndex;

    public MultipleChoice(int id, String text, int points, String[] options, int correctIndex) {
        super(id, text, points);
        if (options.length < 2) {
            throw new IllegalArgumentException("At least 2 options required!");
        }
        this.options = options;
        this.correctIndex = correctIndex;
    }

    @Override
    public void display() {
        System.out.println("\n[" + getId() + "] " + getText() + " (" + getPoints() + " points)");
        for (int i = 0; i < options.length; i++) {
            System.out.println("   " + (i+1) + ". " + options[i]);
        }
    }

    @Override
    public boolean checkAnswer(String answer) {
        try {
            int choice = Integer.parseInt(answer.trim()) - 1;
            return choice == correctIndex;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    @Override
    public String toFileString() {
        return "MCQ|" + getId() + "|" + getText() + "|" + getPoints() + "|" +
                String.join(";", options) + "|" + correctIndex;
    }
}