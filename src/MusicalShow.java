import java.util.ArrayList;

public class MusicalShow extends Show {
    // Объявление переменных
    private Person musicAuthor;
    private final String librettoText;

    // Конструктор
    public MusicalShow(String title, int duration, String librettoText) {
        super(title, duration);
        this.librettoText = librettoText;
    }

    // Необходимый по заданию конструктор со всеми полями (не используется)
    public MusicalShow(String title, int duration, Director director,
                       ArrayList<Actor> listOfActors, Person musicAuthor,
                       String librettoText) {
        super(title, duration, director, listOfActors);
        this.musicAuthor = musicAuthor;
        this.librettoText = librettoText;
    }

    // Назначение автора музыки спектаклю
    public void setMusicAuthor(Person musicAuthor) {
        this.musicAuthor = musicAuthor;
    }

    // Вывод текста либретто
    public void printLibretto() {
        System.out.println(librettoText);
    }
}
