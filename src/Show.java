import  java.util.ArrayList;

public class Show {
    String title;
    int duration;
    Director director;
    ArrayList<Actor> listOfActors;

    public Show(String title, int duration, Director director, ArrayList<Actor> listOfActors) {
        this.title = title;
        this.duration = duration;
        this.director = director;
        this.listOfActors = listOfActors;
    }

    public Show(String title, int duration) {
        this(title, duration, null, new ArrayList<>());
    }

    public void printAllActorsInfo() {
        for (Actor actor : listOfActors) {
            System.out.println(actor);
        }
    }

    public void setDirector(Director director) {
        this.director = director;
    }

    public void printDirectorInfo() {
        if (director == null) {
            System.out.println("Режиссёр не назначен.");
            return;
        }
        System.out.println(director);
    }

    public void addNewActor(Actor newActor) {
        for (Actor actor : listOfActors) {
            if (actor.equals(newActor)) {
                System.out.println("Такой актер уже есть в списке!");
                return;
            }
        }
        listOfActors.add(newActor);
    }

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
