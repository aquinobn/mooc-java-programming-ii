public class Program {
    public static void main(String[] args) {
        Die die = new Die(6);

        for (int i = 0; i < 100; i++) {
            System.out.println(die.throwDie());
        }
    }
}
