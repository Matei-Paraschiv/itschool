package Session6;

public class FlowControl {
    public static void main(String[] args) {
        int valoare = 5;
        System.out.println("while: ");
        printNumbersWhileDo(valoare);
        System.out.println("do while:");
        printNumberDoWhile(5);
        System.out.println("for: ");
        printNumberFor(10);
        System.out.println("for each: ");
        int[] array = {1, 2, 3, 4, 5};
        printNumbersForEach(array);

        System.out.println("Matrice: ");
        int[][] biArray = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        printListOfList(biArray);

        printUnitValue(5);
    }

    public static void printNumbersWhileDo(int number) {
        while (number <= 10) {
            System.out.println("numarul: " + number);
            number++;
        }
    }

    public static void printNumberDoWhile(int number) {
        do {
            System.out.println("numarul: " + number);
            number++;
        } while (number <= 10);
    }

    public static void printNumberFor(int number) {
        for (int i = 0; i <= number; i++)
            System.out.println("numarul: " + i);
    }

    public static void printNumbersForEach(int[] array) {
        for (int number : array)
            System.out.println("numarul este: " + number);
    }

    // int[][] biArray = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
    public static void printListOfList(int[][] biArray) {
        for (int[] array : biArray) {
            for (int number : array) {
                System.out.print(number);
            }
            System.out.println();
        }
    }

    public static void printUnitValue(int value) {
        for (int i = 0; i <= 10; i++) {
            if (i==value) break;

            if (i==2) continue;

            System.out.println("Numar until Value " + i);
        }

    }

}
