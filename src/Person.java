public class Person {
    // Объявление переменных
    protected final String name;
    protected final String surname;
    protected final Gender gender;

    // Конструктор
    public Person(String name, String surname, Gender gender) {
        this.name = name;
        this.surname = surname;
        this.gender = gender;
    }

    // Геттеры
    public String getSurname() {
        return surname;
    }

    // Перегрузка toString для корректного вывода
    @Override
    public String toString() {
        return name + " " + surname;
    }
}
