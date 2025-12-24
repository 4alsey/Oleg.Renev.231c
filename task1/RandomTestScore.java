package task1;

public class TestScore {
    public static void main(String[] args) {
        int score = (int) (Math.random() * 100) + 1;
        String grade;
        
        if (score >= 90) {
            grade = "отлично";
        } else if (score >= 60) {
            grade = "хорошо";
        } else if (score >= 40) {
            grade = "удовлетворительно";
        } else {
            grade = "неудовлетворительно";
        }
        
        System.out.println("Баллы: " + score + " - " + grade);
    }
}