public class ArrayOperations {

    public static void main(String[] args) {

        int[] numbers = {10, 20, 30, 40, 50};

        System.out.println("Size of array: " + numbers.length);

        System.out.println("First element: " + numbers[0]);
        System.out.println("Third element: " + numbers[2]);

        numbers[1] = 25;   
        System.out.println("Updated second element: " + numbers[1]);

        System.out.println("Array elements are:");
        for (int i = 0; i < numbers.length; i++) {
            System.out.println(numbers[i]);
        }

        System.out.println("Using for-each loop:");
        for (int num : numbers) {
            System.out.println(num);
        }
    }
}