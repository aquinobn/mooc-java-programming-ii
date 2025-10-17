package validating;

public class Person {

    private String name;
    private int age;

    public Person(String name, int age) {

        this.name = validateName(name);
        this.age = validateAge(age);
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String validateName(String name) {
        if (name == null) {
            throw new IllegalArgumentException("Parameter (name) can't be null.");            
        }
        if (name.isEmpty()) {
            throw new IllegalArgumentException("Parameter (name) can't be empty.");            
        }
        if (name.length() > 40) {
            throw new IllegalArgumentException("Parameter (name) can't more than 40 characters long.");            
        }
        return name;
    }
    public int validateAge(int age) {
        if (age < 0 || age > 120) {
            throw new IllegalArgumentException("Parameter (age) out of range [0 ... 120].");            
        }
        return age;
    }
}
