public class TripleTacoBox implements TacoBox {

    private int taco;

    public TripleTacoBox() {
        this.taco = 3;
    }

    @Override
    public void eat() {
        if (taco > 0) {
            taco--;
        }
    }

    @Override
    public int tacosRemaining() {
        return this.taco;
    }

}
