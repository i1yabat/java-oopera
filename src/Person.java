public class Person {
    // Объявление переменных
    private final String name;
    private final String surname;
    private final Gender gender;

    // Конструктор
    public Person(String name, String surname, Gender gender) {
        this.name = name;
        this.surname = surname;
        this.gender = gender;
    }

    // Геттеры
    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public Gender getGender() {
        return gender;
    }

    // Перегрузка toString для корректного вывода
    @Override
    public String toString() {
        return name + " " + surname;
    }
}
