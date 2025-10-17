

public class Student implements Comparable<Student> {

    private String name;

    public Student(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name;
    }

    @Override
    public int compareTo(Student arg0) {
        if (arg0 == null) {
            throw new NullPointerException("Cannot compare Student to null.");
        }
        return this.getName().compareToIgnoreCase(arg0.getName());
    }
    
}
