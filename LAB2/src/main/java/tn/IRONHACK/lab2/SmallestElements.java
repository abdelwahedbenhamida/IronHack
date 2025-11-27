package tn.IRONHACK.lab2;

public class SmallestElements {
    public static void findTwoSmallest(int[] numbers) {
        int smallest = Integer.MAX_VALUE;
        int secondSmallest = Integer.MAX_VALUE;

        for (int n : numbers) {
            if (n < smallest) {
                secondSmallest = smallest;
                smallest = n;
            } else if (n < secondSmallest && n != smallest) {
                secondSmallest = n;
            }
        }

        System.out.println("Smallest: " + smallest);
        System.out.println("Second Smallest: " + secondSmallest);
    }

    public static void main(String[] args) {
        int[] array = {5, 2, 8, 1, 3};
        findTwoSmallest(array);
    }
}
