import java.io.*;
import java.util.*;

class QuestionBank {
    private ArrayList<Question> questions;
    private int nextId;

    public QuestionBank() {
        questions = new ArrayList<>();
        nextId = 1;
        loadFromFile();
    }

    public void addQuestion(Question q) {
        questions.add(q);
        saveToFile();
        System.out.println("✓ Question added successfully with ID: " + q.getId());
    }

    public void displayAllQuestions() {
        if (questions.isEmpty()) {
            System.out.println("\n📭 No questions in the bank yet!");
            return;
        }
        System.out.println("\n========== ALL QUESTIONS ==========");
        for (Question q : questions) {
            q.display();
        }
        System.out.println("===================================\n");
    }

    public Question getQuestionById(int id) {
        for (Question q : questions) {
            if (q.getId() == id) {
                return q;
            }
        }
        return null;
    }

    public boolean updateQuestion(int id, Question updatedQuestion) {
        for (int i = 0; i < questions.size(); i++) {
            if (questions.get(i).getId() == id) {
                questions.set(i, updatedQuestion);
                saveToFile();
                System.out.println("✓ Question updated successfully!");
                return true;
            }
        }
        return false;
    }

    public boolean deleteQuestion(int id) {
        for (int i = 0; i < questions.size(); i++) {
            if (questions.get(i).getId() == id) {
                questions.remove(i);
                saveToFile();
                System.out.println("✓ Question deleted successfully!");
                return true;
            }
        }
        return false;
    }

    public int getCount() {
        return questions.size();
    }

    private void saveToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter("questions_bank.txt"))) {
            for (Question q : questions) {
                writer.println(q.toFileString());
            }
        } catch (IOException e) {
            System.out.println("⚠ Error saving data: " + e.getMessage());
        }
    }

    private void loadFromFile() {
        File file = new File("questions_bank.txt");
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Question q = parseQuestionFromString(line);
                if (q != null) {
                    questions.add(q);
                    if (q.getId() >= nextId) {
                        nextId = q.getId() + 1;
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("⚠ Error loading data: " + e.getMessage());
        }
    }

    private Question parseQuestionFromString(String line) {
        String[] parts = line.split("\\|");
        if (parts.length < 5) return null;

        try {
            int id = Integer.parseInt(parts[1]);
            String text = parts[2];
            int points = Integer.parseInt(parts[3]);

            switch (parts[0]) {
                case "MCQ":
                    String[] options = parts[4].split(";");
                    int correctIndex = Integer.parseInt(parts[5]);
                    return new MultipleChoice(id, text, points, options, correctIndex);
                case "TF":
                    boolean correct = Boolean.parseBoolean(parts[4]);
                    return new TrueFalse(id, text, points, correct);
                case "SA":
                    return new ShortAnswer(id, text, points, parts[4]);
                default:
                    return null;
            }
        } catch (Exception e) {
            return null;
        }
    }

    public void exportToCSV() {
        try (PrintWriter writer = new PrintWriter(new FileWriter("export_questions.csv"))) {
            writer.println("ID,Type,Question,Points,Options/Answer");
            for (Question q : questions) {
                String type = q instanceof MultipleChoice ? "Multiple Choice" :
                        (q instanceof TrueFalse ? "True/False" : "Short Answer");
                writer.println(q.getId() + "," + type + "," + q.getText() + "," + q.getPoints() + ",\"-\"");
            }
            System.out.println("✓ Exported " + questions.size() + " questions to export_questions.csv");
        } catch (IOException e) {
            System.out.println("⚠ Export failed: " + e.getMessage());
        }
    }

    public void importFromCSV(String filename) {
        System.out.println("⚠ Import feature: Place CSV file as 'import.csv'");
    }

    public int getNextId() { return nextId; }
    public void incrementNextId() { nextId++; }
}