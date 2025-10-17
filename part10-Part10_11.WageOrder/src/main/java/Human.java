
public class Human implements Comparable<Human> {

    private int wage;
    private String name;

    public Human(String name, int wage) {
        this.name = name;
        this.wage = wage;
    }

    public String getName() {
        return name;
    }

    public int getWage() {
        return wage;
    }

    @Override
    public String toString() {
        return name + " " + wage;
    }

    @Override
    public int compareTo(Human arg0) {
        if (arg0 == null) {
            throw new NullPointerException("Cannot compare Human to null.");
        }
        return arg0.wage - this.wage;
    }    
}
