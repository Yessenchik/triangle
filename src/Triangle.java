public class Triangle {
    private char[][] arr;

    public Triangle(int height) {
        arr = new char[height][2 * height - 1];

        for (int i = 0; i < height; i++) {
            for (int j = 0; j < 2 * height - 1; j++) {
                arr[i][j] = ' ';
            }
        }

        for (int i = 0; i < height; i++) {
            arr[i][height - 1 - i] = '/';
            arr[i][height - 1 + i] = '\\';
            if (i == height - 1) {
                for (int j = height - i; j < height - 1 + i; j++) {
                    arr[i][j] = '_';
                }
            }
        }

        int innerHeight = height / 2;
        for (int i = 0; i < innerHeight; i++) {
            arr[i + innerHeight][height - 1 - i] = '/';
            arr[i + innerHeight][height - 1 + i] = '\\';
            if (i == innerHeight - 1) {
                for (int j = height - i; j < height - 1 + i; j++) {
                    arr[i + innerHeight][j] = '_';
                }
            }
        }
    }

    public void print() {
        for (char[] row : arr) {
            for (char c : row) {
                System.out.print(c);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Triangle t = new Triangle(9);
        t.print();
    }
}