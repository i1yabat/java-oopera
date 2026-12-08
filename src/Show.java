import  java.util.ArrayList;

public class Show {
    // Объявление переменных
    private final String title;
    private final int duration;
    private Director director;
    private final ArrayList<Actor> listOfActors;

    // Конструктор
    public Show(String title, int duration) {
        this.title = title;
        this.duration = duration;
        this.listOfActors = new ArrayList<>();
    }

    // Необходимый по заданию конструктор со всеми полями (не используется)
    public Show(String title, int duration, Director director,
                ArrayList<Actor> listOfActors) {
        this.title = title;
        this.duration = duration;
        this.director = director;
        this.listOfActors = new ArrayList<>(listOfActors);
    }

    // Вывод информации о всех актерах
    public void printAllActorsInfo() {
        for (Actor actor : listOfActors) {
            System.out.println(actor);
        }
    }

    // Назначение директора спектаклю
    public void setDirector(Director director) {
        this.director = director;
    }

    // Вывод информации о директоре
    public void printDirectorInfo() {
        if (director == null) {
            System.out.println("Режиссёр не назначен.");
            return;
        }
        System.out.println(director);
    }

    // Добавление нового актера в список
    public void addNewActor(Actor newActor) {
        for (Actor actor : listOfActors) {
            if (actor.equals(newActor)) {
                System.out.println("Такой актер уже есть в списке!");
                return;
            }
        }
        listOfActors.add(newActor);
    }

    // Замена актера в списке
    public void changeActor(Actor newActor, String oldActorSurname) {
        for (int i = 0; i < listOfActors.size(); i++) {
            Actor actor = listOfActors.get(i);

            if (actor.getSurname().equals(oldActorSurname)) {
                if (!actor.equals(newActor) && listOfActors.contains(newActor)) {
                    System.out.println("Новый актёр уже есть в списке!");
                    return;
                }
                listOfActors.set(i, newActor);
                System.out.println("Актёр успешно заменён!");
                return;
            }
        }
        System.out.println("Актёра, которого вы хотите заменить, нет в списке!");
    }
}
