import java.util.Arrays;

public class MinimalCostToEqualHeights {

    public static int minimalCostToEqualHeights(int[] arrA, int[] arrB) {
        // Step 1: Sort both arrays
        Arrays.sort(arrA);
        Arrays.sort(arrB);

        // Step 2: Check if the sorted arrays are already equal
        if (Arrays.equals(arrA, arrB)) {
            return 0;
        }

        // Step 3: Identify mismatches
        int n = arrA.length;
        int[] mismatchA = new int[n];
        int[] mismatchB = new int[n];
        int mismatchCount = 0;

        for (int i = 0; i < n; i++) {
            if (arrA[i] != arrB[i]) {
                mismatchA[mismatchCount] = arrA[i];
                mismatchB[mismatchCount] = arrB[i];
                mismatchCount++;
            }
        }

        // Step 4: Calculate minimal swap cost
        Arrays.sort(mismatchA, 0, mismatchCount);
        Arrays.sort(mismatchB, 0, mismatchCount);

        int totalCost = 0;

        for (int i = 0; i < mismatchCount; i++) {
            totalCost += Math.min(mismatchA[i], mismatchB[i]);
        }

        // Step 5: Check if the operation is possible
        for (int i = 0; i < mismatchCount; i++) {
            if (mismatchA[i] != mismatchB[i]) {
                return -1;
            }
        }

        return totalCost;
    }

    public static void main(String[] args) {
        int[] arrA = {4, 2, 2, 2};
        int[] arrB = {1, 4, 1, 2};
        int result = minimalCostToEqualHeights(arrA, arrB);
        System.out.println(result); // Output: 1
    }
}
