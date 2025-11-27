package tn.IRONHACK.lab2;

public class ArrayDifference {
    public static int getDifference(int[] numbers) {
        int min = numbers[0];
        int max = numbers[0];

        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] < min) {
                min = numbers[i];
            }
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }

        return max - min;
    }

    public static void main(String[] args) {
        int[] array = {3, 10, 6, 1, 15};
        System.out.println("Difference: " + getDifference(array));
    }
}
