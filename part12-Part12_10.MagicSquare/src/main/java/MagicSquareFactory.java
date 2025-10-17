public class MagicSquareFactory {

    public MagicSquare createMagicSquare(int size) {

        MagicSquare square = new MagicSquare(size);

        // changed code: Siamese method for odd sizes
        if (size % 2 == 0) {
            // method is specified to work for odd sizes; return empty/initialized square for even sizes
            return square;
        }

        int n = size;
        int row = 0;
        int col = n / 2;

        for (int num = 1; num <= n * n; num++) {
            square.placeValue(col, row, num);

            int nextRow = (row - 1 + n) % n;
            int nextCol = (col + 1) % n;

            if (square.readValue(nextCol, nextRow) != 0) {
                // occupied: move down one from current position
                row = (row + 1) % n;
                // col remains the same
            } else {
                // otherwise move to the computed cell
                row = nextRow;
                col = nextCol;
            }
        }

        return square;
    }

}
