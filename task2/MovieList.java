package task2;

import java.util.ArrayList;
import java.util.Scanner;

public class MovieList {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> movies = new ArrayList<>();
        final int MAX_MOVIES = 30;
        
        System.out.println("Добавьте фильмы в список для просмотра (максимум " + MAX_MOVIES + ")");
        System.out.println("Для завершения введите 'выход'");
        
        while (movies.size() < MAX_MOVIES) {
            System.out.print("Введите название фильма: ");
            String movie = scanner.nextLine();
            
            if (movie.equalsIgnoreCase("выход")) {
                break;
            }
            
            if (!movie.trim().isEmpty()) {
                movies.add(movie);
                System.out.println("Фильм добавлен! Осталось мест: " + (MAX_MOVIES - movies.size()));
            }
        }
        
        // Вывод списка фильмов
        if (movies.isEmpty()) {
            System.out.println("Список фильмов пуст.");
        } else {
            System.out.println("\nВаш список фильмов для просмотра:");
            for (int i = 0; i < movies.size(); i++) {
                System.out.println((i + 1) + ". " + movies.get(i));
            }
            System.out.println("Всего фильмов: " + movies.size());
        }
        
        scanner.close();
    }
}