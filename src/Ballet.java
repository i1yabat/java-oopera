import java.util.ArrayList;

public class Ballet extends MusicalShow {
    // Объявление переменных
    private Person choreographer;

    // Конструктор
    public Ballet(String title, int duration, String librettoText) {
        super(title, duration, librettoText);
    }

    // Необходимый по заданию конструктор со всеми полями (не используется)
    public Ballet(String title, int duration, Director director,
                  ArrayList<Actor> listOfActors, Person musicAuthor,
                  String librettoText, Person choreographer) {
        super(title, duration, director, listOfActors, musicAuthor, librettoText);
        this.choreographer = choreographer;
    }

    // Назначение хореографа спектаклю
    public void setChoreographer(Person choreographer) {
        this.choreographer = choreographer;
    }
}
