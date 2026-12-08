import java.util.ArrayList;

public class Theatre {
    public static void main(String[] args) {
        new Theatre().run(); // Функция запуска программы
    }

    private void run() {
        // Подготовка списков сотрудников театра
        ArrayList<Actor> actors = createActors();
        ArrayList<Director> directors = createDirectors();
        ArrayList<Person> choreographers = createChoreographers();
        ArrayList<Person> musicAuthors = createMusicAuthors();

        // Создание спектаклей: Обычный, Опера, Балет
        Show show = new Show("Revizor", 120);
        Opera opera = new Opera("Karmen (opera)", 120, "Libretto text Opera", 10);
        Ballet ballet = new Ballet("Schelkunchik (ballet)", 160, "Libretto text Ballet");

        // Назначаем директоров каждому спектаклю (В задании не сказано, но так логичнее)
        show.setDirector(directors.get(0));
        opera.setDirector(directors.get(0));
        ballet.setDirector(directors.get(1));

        // Назначаем автора музыки и хореографа спектаклю (через список, хоть он и один)
        opera.setMusicAuthor(musicAuthors.get(0));
        ballet.setMusicAuthor(musicAuthors.get(0));
        ballet.setChoreographer(choreographers.get(0));

        // Для наглядности создаем объекты для актеров (можно было передавать в методы сразу actors.get())
        Actor ilya = actors.get(0);
        Actor alina = actors.get(1);
        Actor alex = actors.get(2);

        // Распределяем актеров на спектакли
        show.addNewActor(ilya);
        show.addNewActor(alina);

        opera.addNewActor(alina);
        opera.addNewActor(alex);

        ballet.addNewActor(ilya);
        ballet.addNewActor(alex);

        // Выводим списки актеров для спектаклей
        System.out.println("Актёры обычного спектакля:");
        show.printAllActorsInfo();

        System.out.println("Актёры оперы:");
        opera.printAllActorsInfo();

        System.out.println("Актёры балета:");
        ballet.printAllActorsInfo();

        // Заменяем актера
        System.out.println("Замена актёра в обычном спектакле:");
        show.changeActor(alex, ilya.getSurname());
        show.printAllActorsInfo();

        // Заменяем несуществующего актера
        System.out.println("Попытка заменить отсутствующего актёра в опере:");
        opera.changeActor(ilya, "Bondarchuk");

        // Выводим либретто
        System.out.println("Либретто оперы:");
        opera.printLibretto();

        System.out.println("Либретто балета:");
        ballet.printLibretto();
    }

    // Создание списка актеров
    private ArrayList<Actor> createActors() {
        ArrayList<Actor> actors = new ArrayList<>();
        actors.add(new Actor("Ilya", "Bat", Gender.MALE, 179));
        actors.add(new Actor("Alina", "Tin", Gender.FEMALE, 168));
        actors.add(new Actor("Alex", "Ove", Gender.MALE, 190));

        return actors;
    }

    // Создание списка директоров
    private ArrayList<Director> createDirectors() {
        ArrayList<Director> directors = new ArrayList<>();
        directors.add(new Director("Kventin", "Tarantino", Gender.MALE, 20));
        directors.add(new Director("George", "Lucas", Gender.MALE, 8));

        return directors;
    }

    // Создание списка хореографов (В задании он один)
    private ArrayList<Person> createChoreographers() {
        ArrayList<Person> choreographers = new ArrayList<>();
        choreographers.add(new Person("Jon", "Krasinski", Gender.MALE));

        return choreographers;
    }

    // Создание списка авторов музыки (В задании он один)
    private ArrayList<Person> createMusicAuthors() {
        ArrayList<Person> musicAuthors = new ArrayList<>();
        musicAuthors.add(new Person("Grigoriy", "Leps", Gender.MALE));

        return musicAuthors;
    }
}
