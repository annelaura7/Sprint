public class ArrayInitializer {
    
    // Method to fill an array with values from 1 to n
    public int[] fillArray(int n) {
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = i + 1;  // Filling array with values 1, 2, 3, ...
        }
        return arr;
    }
}

public class Main {
    
    public static void main(String[] args) {

        ArrayInitializer initializer = new ArrayInitializer();
        int[] result = initializer.fillArray(5);

        for (int num : result) {
            System.out.print(num + " ");
        }
    }
}
