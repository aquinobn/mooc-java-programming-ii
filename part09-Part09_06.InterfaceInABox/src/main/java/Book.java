public class Book implements Packable {


    private String autor;
    private String title;
    private double weight;

    public Book(String autor, String title, double weight) {
        this.autor = autor;
        this.title = title;
        this.weight = weight;
    }

    @Override
    public double weight() {
        return this.weight;
    }

    @Override
    public String toString() {        
        return autor+": "+title;
    }
    
}
