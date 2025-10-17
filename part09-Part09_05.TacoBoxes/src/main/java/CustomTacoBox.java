public class CustomTacoBox implements TacoBox {

    private int taco;

    public CustomTacoBox(int tacos) {
        this.taco = tacos;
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
