import java.util.ArrayList;

public class Ballet extends MusicalShow {
    Person choreographer;

    public Ballet(String title, int duration, Director director, ArrayList<Actor> listOfActors, Person musicAuthor,
                  String librettoText, Person choreographer) {
        super(title, duration, director, listOfActors, musicAuthor, librettoText);
        this.choreographer = choreographer;
    }

    public Ballet(String title, int duration, String librettoText) {
        this(title, duration, null, new ArrayList<>(), null, librettoText, null);
    }

    public void setChoreographer(Person choreographer) {
        this.choreographer = choreographer;
    }
}
