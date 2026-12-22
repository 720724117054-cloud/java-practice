abstract class Question {
    String questionText;
    final int marks;

    Question(String text, int marks) {
        this.questionText = text;
        this.marks = marks;
    }

    abstract void evaluateAnswer(String answer);

    void displayQuestion() {
        System.out.println("Question: " + questionText);
        System.out.println("Maximum Marks: " + marks);
    }
}

class MCQ extends Question {
    MCQ(String text, int marks) {
        super(text, marks);
    }

    void evaluateAnswer(String answer) {
        if (answer.equalsIgnoreCase("A")) {
            System.out.println("Correct Answer! Marks: " + marks);
        } else {
            System.out.println("Wrong Answer! Marks: 0");
        }
    }
}

class Descriptive extends Question {
    Descriptive(String text, int marks) {
        super(text, marks);
    }

    void evaluateAnswer(String answer) {
        if (answer.length() >= 20) {
            System.out.println("Answer accepted. Marks: " + marks);
        } else {
            System.out.println("Insufficient answer. Marks: 0");
        }
    }
}

public class Main2 {
    public static void main(String[] args) {
        Question q1 = new MCQ("Java is a programming language?", 5);
        Question q2 = new Descriptive("Explain Java inheritance", 10);

        q1.displayQuestion();
        q1.evaluateAnswer("A");

        q2.displayQuestion();
        q2.evaluateAnswer("Java supports inheritance");
    }
}