import java.util.ArrayList;

public class Ballet extends MusicalShow {
    // Объявление переменных
    private Person choreographer;

    // Конструктор
    public Ballet(String title, int duration, String librettoText) {
        super(title, duration, librettoText);
    }

    // Назначение хореографа спектаклю
    public void setChoreographer(Person choreographer) {
        this.choreographer = choreographer;
    }
}
