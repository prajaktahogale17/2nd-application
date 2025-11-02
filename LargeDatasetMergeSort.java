import java.util.*;
public class LargeDatasetMergeSort {
    public static void merge(int arr[], int left, int mid, int right) {
        int nL = mid - left + 1;
        int nR = right - mid;
        int L[] = new int[nL];
        int R[] = new int[nR];
        for (int i = 0; i < nL; i++)
            L[i] = arr[left + i];
        for (int j = 0; j < nR; j++)
            R[j] = arr[mid + 1 + j];
        int i = 0, j = 0;
        int k = left;
        while (i < nL && j < nR) {
            if (L[i] <= R[j]) {
                arr[k] = L[i];
                i++;
            } else {
                arr[k] = R[j];
                j++;
            }
            k++;
        }
        while (i < nL) {
            arr[k] = L[i];
            i++;
            k++;
        }
        while (j < nR) {
            arr[k] = R[j];
            j++;
            k++;
        }
    }
    public static void mergeSort(int arr[], int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of elements in the dataset: ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        Random rand = new Random();
        for (int i = 0; i < n; i++) {
            arr[i] = rand.nextInt(100000);
        }
        System.out.println("\nUnsorted dataset (first 20 elements):");
        for (int i = 0; i < Math.min(20, n); i++)
            System.out.print(arr[i] + " ");
        System.out.println();
        mergeSort(arr, 0, n - 1);
        System.out.println("\nSorted dataset (first 20 elements):");
        for (int i = 0; i < Math.min(20, n); i++)
            System.out.print(arr[i] + " ");
        System.out.println();
    }
}
