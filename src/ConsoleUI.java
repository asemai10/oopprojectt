import java.util.*;

class ConsoleUI {
    private Scanner scanner;
    private QuestionBank bank;

    public ConsoleUI() {
        scanner = new Scanner(System.in);
        bank = new QuestionBank();
    }

    public void start() {
        while (true) {
            displayMenu();
            int choice = getIntInput("Enter choice: ", 1, 7);

            switch (choice) {
                case 1: createQuestion(); break;
                case 2: bank.displayAllQuestions(); break;
                case 3: updateQuestion(); break;
                case 4: deleteQuestion(); break;
                case 5: exportData(); break;
                case 6: importData(); break;
                case 7:
                    System.out.println("\n👋 Goodbye! Data saved to questions_bank.txt");
                    return;
            }
        }
    }

    private void displayMenu() {
        System.out.println("\n╔════════════════════════════════╗");
        System.out.println("║     QUIZ MASTER QUESTION BANK   ║");
        System.out.println("╠════════════════════════════════╣");
        System.out.println("║ 1. Create New Question         ║");
        System.out.println("║ 2. View All Questions          ║");
        System.out.println("║ 3. Update Question             ║");
        System.out.println("║ 4. Delete Question             ║");
        System.out.println("║ 5. Export to CSV               ║");
        System.out.println("║ 6. Import from File            ║");
        System.out.println("║ 7. Exit                        ║");
        System.out.println("╚════════════════════════════════╝");
    }

    private void createQuestion() {
        System.out.println("\n--- CREATE NEW QUESTION ---");
        System.out.println("Select question type:");
        System.out.println("1. Multiple Choice");
        System.out.println("2. True/False");
        System.out.println("3. Short Answer");

        int type = getIntInput("Type: ", 1, 3);
        scanner.nextLine();

        String text = getNonEmptyInput("Enter question text: ");
        int points = getIntInput("Enter points (1-100): ", 1, 100);
        int id = bank.getNextId();

        try {
            switch (type) {
                case 1:
                    int numOptions = getIntInput("Number of options (2-6): ", 2, 6);
                    String[] options = new String[numOptions];
                    for (int i = 0; i < numOptions; i++) {
                        options[i] = getNonEmptyInput("Option " + (i+1) + ": ");
                    }
                    int correct = getIntInput("Correct option number (1-" + numOptions + "): ", 1, numOptions);
                    bank.addQuestion(new MultipleChoice(id, text, points, options, correct-1));
                    break;

                case 2:
                    boolean correctBool = getBooleanInput("Correct answer (true/false): ");
                    bank.addQuestion(new TrueFalse(id, text, points, correctBool));
                    break;

                case 3:
                    String correctAnswer = getNonEmptyInput("Enter correct answer: ");
                    bank.addQuestion(new ShortAnswer(id, text, points, correctAnswer));
                    break;
            }
            bank.incrementNextId();
        } catch (IllegalArgumentException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    private void updateQuestion() {
        bank.displayAllQuestions();
        if (bank.getCount() == 0) return;

        int id = getIntInput("Enter question ID to update: ", 1, 999);
        Question oldQ = bank.getQuestionById(id);

        if (oldQ == null) {
            System.out.println("❌ Question not found!");
            return;
        }

        System.out.println("\nCurrent question:");
        oldQ.display();
        System.out.println("\nEnter new details (or press Enter to keep current):");
        scanner.nextLine();

        String newText = scanner.nextLine();
        if (newText.isEmpty()) newText = oldQ.getText();

        System.out.print("New points (or Enter to keep " + oldQ.getPoints() + "): ");
        String pointsStr = scanner.nextLine();
        int newPoints = pointsStr.isEmpty() ? oldQ.getPoints() : Integer.parseInt(pointsStr);

        try {
            if (oldQ instanceof MultipleChoice) {
                System.out.println("⚠ For multiple choice, please delete and recreate to update options.");
            } else if (oldQ instanceof TrueFalse) {
                boolean newAnswer = getBooleanInput("New correct answer (true/false): ");
                bank.updateQuestion(id, new TrueFalse(id, newText, newPoints, newAnswer));
            } else if (oldQ instanceof ShortAnswer) {
                String newAnswer = getNonEmptyInput("New correct answer: ");
                bank.updateQuestion(id, new ShortAnswer(id, newText, newPoints, newAnswer));
            }
        } catch (Exception e) {
            System.out.println("❌ Update failed: " + e.getMessage());
        }
    }

    private void deleteQuestion() {
        bank.displayAllQuestions();
        if (bank.getCount() == 0) return;

        int id = getIntInput("Enter question ID to delete: ", 1, 999);
        if (bank.deleteQuestion(id)) {
            System.out.println("✓ Question deleted!");
        } else {
            System.out.println("❌ Question not found!");
        }
    }

    private void exportData() {
        bank.exportToCSV();
    }

    private void importData() {
        System.out.println("\n--- IMPORT DATA ---");
        System.out.println("1. Import from CSV");
        System.out.println("2. Import from TXT backup");
        int choice = getIntInput("Choice: ", 1, 2);

        if (choice == 1) {
            bank.importFromCSV("import.csv");
        } else {
            System.out.println("⚠ To restore from backup, copy questions_bank.txt.bak to questions_bank.txt");
        }
    }

    private int getIntInput(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(scanner.nextLine());
                if (value >= min && value <= max) return value;
                System.out.println("❌ Please enter number between " + min + " and " + max);
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid input! Please enter a number.");
            }
        }
    }

    private String getNonEmptyInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) return input;
            System.out.println("❌ Input cannot be empty!");
        }
    }

    private boolean getBooleanInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim().toLowerCase();
            if (input.equals("true") || input.equals("t") || input.equals("1")) return true;
            if (input.equals("false") || input.equals("f") || input.equals("0")) return false;
            System.out.println("❌ Please enter true/false");
        }
    }
}