import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class QuizApp {
    private static int currentQuestion = 0;
    private static int score = 0;

    // Вопросы, ответы и правильные варианты
    private static String[] questions = {
            "Столица Франции?",
            "Сколько планет в Солнечной системе?",
            "Кто написал 'Войну и мир'?"
    };

    private static String[][] options = {
            {"Берлин", "Париж", "Лондон", "Рим"},
            {"7", "8", "9", "10"},
            {"Достоевский", "Пушкин", "Толстой", "Гоголь"}
    };

    private static int[] correctAnswers = {1, 1, 2}; // индексы правильных ответов

    public static void main(String[] args) {
        JFrame frame = new JFrame("Викторина");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 300);
        frame.setLayout(new BorderLayout());

        JLabel questionLabel = new JLabel("Вопрос", SwingConstants.CENTER);
        questionLabel.setFont(new Font("Arial", Font.BOLD, 18));
        frame.add(questionLabel, BorderLayout.NORTH);

        JPanel answersPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        JButton[] answerButtons = new JButton[4];

        for (int i = 0; i < 4; i++) {
            answerButtons[i] = new JButton("Ответ " + (i + 1));
            answerButtons[i].setFont(new Font("Arial", Font.PLAIN, 16));
            answersPanel.add(answerButtons[i]);

            int index = i; // нужно для использования внутри лямбды
            answerButtons[i].addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    checkAnswer(index, questionLabel, answerButtons, frame);
                }
            });
        }

        frame.add(answersPanel, BorderLayout.CENTER);

        loadQuestion(questionLabel, answerButtons);

        frame.setVisible(true);
    }

    private static void loadQuestion(JLabel questionLabel, JButton[] buttons) {
        if (currentQuestion < questions.length) {
            questionLabel.setText("Вопрос " + (currentQuestion + 1) + ": " + questions[currentQuestion]);
            for (int i = 0; i < 4; i++) {
                buttons[i].setText(options[currentQuestion][i]);
            }
        } else {
            JOptionPane.showMessageDialog(null,
                    "Викторина окончена! Ваш результат: " + score + "/" + questions.length,
                    "Результат", JOptionPane.INFORMATION_MESSAGE);
            System.exit(0);
        }
    }

    private static void checkAnswer(int selected, JLabel questionLabel, JButton[] buttons, JFrame frame) {
        if (selected == correctAnswers[currentQuestion]) {
            score++;
        }
        currentQuestion++;
        loadQuestion(questionLabel, buttons);
    }
}
