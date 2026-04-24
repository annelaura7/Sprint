 public class ArrayInitializer {

    public int[] fillArray(int max) {

        // Kui max on väiksem kui 1, tagastame tühja massiivi
        if (max < 1) {
            return new int[0];  // Returns an empty array
        }

        // Loome massiivi suuruseks max
        int[] array = new int[max];

        // Täidame massiivi väärtustega 1 kuni max
        for (int i = 0; i < max; i++) {
            array[i] = i + 1;  // Assign values from 1 to max
        }

        return array;
    }
}
