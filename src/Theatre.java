import java.util.ArrayList;

public class Theatre {
    public static void main(String[] args) {
        new Theatre().run();
    }

    private void run() {
        ArrayList<Actor> actors = createActors();
        ArrayList<Director> directors = createDirectors();
        ArrayList<Person> choreographers = createChoreographers();
        ArrayList<Person> musicAuthors = createMusicAuthors();

        Show show = new Show("Revizor", 120);
        Opera opera = new Opera("Karmen (opera)", 120, "Libretto text Opera", 10);
        Ballet ballet = new Ballet("Schelkunchik (ballet)", 160, "Libretto text Ballet");

        show.setDirector(directors.get(0));
        opera.setDirector(directors.get(0));
        ballet.setDirector(directors.get(1));

        opera.setMusicAuthor(musicAuthors.get(0));
        ballet.setMusicAuthor(musicAuthors.get(0));
        ballet.setChoreographer(choreographers.get(0));

        Actor ilya = actors.get(0);
        Actor alina = actors.get(1);
        Actor alex = actors.get(2);

        show.addNewActor(ilya);
        show.addNewActor(alina);

        opera.addNewActor(alina);
        opera.addNewActor(alex);

        ballet.addNewActor(ilya);
        ballet.addNewActor(alex);

        System.out.println("Актёры обычного спектакля:");
        show.printAllActorsInfo();

        System.out.println("Актёры оперы:");
        opera.printAllActorsInfo();

        System.out.println("Актёры балета:");
        ballet.printAllActorsInfo();

        System.out.println("Замена актёра в обычном спектакле:");
        show.changeActor(alex, ilya.getSurname());
        show.printAllActorsInfo();

        System.out.println("Попытка заменить отсутствующего актёра в опере:");
        opera.changeActor(ilya, "Bondarchuk");

        System.out.println("Либретто оперы:");
        opera.printLibretto();

        System.out.println("Либретто балета:");
        ballet.printLibretto();
    }

    private ArrayList<Actor> createActors() {
        ArrayList<Actor> actors = new ArrayList<>();
        actors.add(new Actor("Ilya", "Bat", Gender.MALE, 179));
        actors.add(new Actor("Alina", "Tin", Gender.FEMALE, 168));
        actors.add(new Actor("Alex", "Ove", Gender.MALE, 190));

        return actors;
    }

    private ArrayList<Director> createDirectors() {
        ArrayList<Director> directors = new ArrayList<>();
        directors.add(new Director("Kventin", "Tarantino", Gender.MALE, 20));
        directors.add(new Director("George", "Lucas", Gender.MALE, 8));

        return directors;
    }

    private ArrayList<Person> createChoreographers() {
        ArrayList<Person> choreographers = new ArrayList<>();
        choreographers.add(new Person("Jon", "Krasinski", Gender.MALE));

        return choreographers;
    }

    private ArrayList<Person> createMusicAuthors() {
        ArrayList<Person> musicAuthors = new ArrayList<>();
        musicAuthors.add(new Person("Grigoriy", "Leps", Gender.MALE));

        return musicAuthors;
    }
}
