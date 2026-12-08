public class Director extends Person {
    // Объявление переменных
    private int numberOfShows;

    // Конструктор
    public Director(String name, String surname, Gender gender, int numberOfShows) {
        super(name, surname, gender);
        this.numberOfShows = numberOfShows;
    }
}
