import java.util.ArrayList;

public class Opera extends MusicalShow {
    // Объявление переменных
    private final int choirSize;

    // Конструктор
    public Opera(String title, int duration, String librettoText, int choirSize) {
        super(title, duration, librettoText);
        this.choirSize = choirSize;
    }
}
