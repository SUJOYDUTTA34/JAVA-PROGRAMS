public class P03BArrayLengths {
    public static void main(String[] args) {
        // Each row of a two-dimensional array can have a different length.
        int[][] values = {{10, 20, 30}, {40, 50}, {60, 70, 80, 90}};

        System.out.println("Number of rows = " + values.length);
        for (int i = 0; i < values.length; i++) {
            System.out.print("Row " + i + " has " + values[i].length + " elements:");
            for (int j = 0; j < values[i].length; j++) {
                System.out.print(" " + values[i][j]);
            }
            System.out.println();
        }
    }
}
