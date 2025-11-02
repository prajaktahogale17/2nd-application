import java.util.*;
public class LibrarySortDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter " + n + " integers:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("\nUnsorted array:");
        System.out.println(Arrays.toString(arr));
        Arrays.sort(arr);
        System.out.println("\nSorted array using Arrays.sort():");
        System.out.println(Arrays.toString(arr));
        List<String> names = new ArrayList<>();
        System.out.println("\nEnter 5 student names:");
        for (int i = 0; i < 5; i++) {
            names.add(sc.next());
        }
        System.out.println("\nUnsorted names:");
        System.out.println(names);
        Collections.sort(names);
        System.out.println("\nSorted names using Collections.sort():");
        System.out.println(names);
        
    }
}

