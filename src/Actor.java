import java.util.Objects;

public class Actor extends Person {
    // Объявление переменных
    private final int height;

    // Конструктор
    public Actor (String name, String surname, Gender gender, int height) {
        super(name, surname, gender);
        this.height = height;
    }

    // Перегрузка toString для корректного вывода
    @Override
    public String toString() {
        return name + " " + surname + " (" + height + ")";
    }

    // Перегрузка equals для корректного сравнения актеров
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null) return false;
        if (obj.getClass() != this.getClass()) return false;
        Actor otherActor = (Actor) obj;
        return name.equals(otherActor.name) &&
                surname.equals(otherActor.surname) &&
                height == otherActor.height;
    }

    // Перегрузка hashCode для корректного сравнения актеров
    @Override
    public int hashCode() {
        return Objects.hash(name, surname, height);
    }
}
