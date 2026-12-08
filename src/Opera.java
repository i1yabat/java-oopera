import java.util.ArrayList;

public class Opera extends MusicalShow {
    // Объявление переменных
    private final int choirSize;

    // Конструктор
    public Opera(String title, int duration, String librettoText, int choirSize) {
        super(title, duration, librettoText);
        this.choirSize = choirSize;
    }

    // Необходимый по заданию конструктор со всеми полями (не используется)
    public Opera(String title, int duration, Director director,
                 ArrayList<Actor> listOfActors, Person musicAuthor,
                 String librettoText, int choirSize) {
        super(title, duration, director, listOfActors, musicAuthor, librettoText);
        this.choirSize = choirSize;
    }
}
