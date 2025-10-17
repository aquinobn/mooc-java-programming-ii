import java.util.ArrayList;
import java.util.List;

public class Pipe<T> {
    
    public List<T> pipe;

    public Pipe() {
        this.pipe = new ArrayList<>();
    }

    public void putIntoPipe(T value) {
        if (value != null) {
            pipe.add(value);
        }
    }

    public T takeFromPipe() {
        if (isInPipe()) {
            return null;
        }
        return pipe.remove(0);
    }

    public boolean isInPipe() {
        return pipe.isEmpty();
    }
}
