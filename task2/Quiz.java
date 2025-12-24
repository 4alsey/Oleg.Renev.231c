package task2;

import java.util.Scanner;

public class QuizGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[][] questions = {
            {"Столица Франции?", "1. Лондон 2. Берлин 3. Париж", "3"},
            {"Сколько планет в Солнечной системе?", "1. 7 2. 8 3. 9", "2"},
            {"Самое большое млекопитающее?", "1. Слон 2. Синий кит 3. Жираф", "2"},
            {"Год основания Москвы?", "1. 1147 2. 1247 3. 1347", "1"},
            {"Химический символ золота?", "1. Go 2. Au 3. Gd", "2"},
            {"Сколько часов в сутках?", "1. 20 2. 24 3. 28", "2"},
            {"Самая длинная река в мире?", "1. Амазонка 2. Нил 3. Янцзы", "1"},
            {"Кто написал 'Войну и мир'?", "1. Достоевский 2. Толстой 3. Пушкин", "2"},
            {"Сколько сторон у шестиугольника?", "1. 5 2. 6 3. 7", "2"},
            {"Самая высокая гора в мире?", "1. К2 2. Эверест 3. Килиманджаро", "2"}
        };
        
        int score = 0;
        
        System.out.println("Добро пожаловать в викторину!");
        System.out.println("Отвечайте на вопросы, вводя номер правильного ответа.\n");
        
        for (int i = 0; i < questions.length; i++) {
            System.out.println("Вопрос " + (i + 1) + ": " + questions[i][0]);
            System.out.println(questions[i][1]);
            System.out.print("Ваш ответ: ");
            
            String answer = scanner.nextLine();
            
            if (answer.equals(questions[i][2])) {
                System.out.println("Правильно!\n");
                score++;
            } else {
                System.out.println("Неправильно! Правильный ответ: " + questions[i][2] + "\n");
            }
        }
        
        System.out.println("Викторина завершена!");
        System.out.println("Ваш результат: " + score + "/" + questions.length);
        
        scanner.close();
    }
}