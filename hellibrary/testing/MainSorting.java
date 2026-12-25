import hellibrary.linkedlist.Linklist;
import hellibrary.sorting.BubbleSort;
import hellibrary.sorting.InsertionSort;
import hellibrary.sorting.MergeSort;
import hellibrary.sorting.QuickSort;
import hellibrary.sorting.SelectionSort;
import hellibrary.sorting.ShellSort;
import java.util.Arrays;

public class MainSorting {
    static final int[] DATA = {42, 7, 19, 3, 25, 7, 1};

    static Linklist buatList() {
        Linklist list = new Linklist();
        for (int x : DATA) list.addLast(x);
        return list;
    }

    static void tampil(String nama, int[] arr, Linklist list) {
        System.out.println("\n=== " + nama + " ===");
        System.out.println("Array      : " + Arrays.toString(arr));
        System.out.println("LinkedList : " + list);
    }

    public static void main(String[] args) {
        System.out.println("Data awal  : " + Arrays.toString(DATA));

        int[] arr = DATA.clone();
        Linklist list = buatList();
        BubbleSort.sort(arr);
        BubbleSort.sort(list);
        tampil("BUBBLE SORT", arr, list);

        arr = DATA.clone();
        list = buatList();
        InsertionSort.sort(arr);
        InsertionSort.sort(list);
        tampil("INSERTION SORT", arr, list);

        arr = DATA.clone();
        list = buatList();
        SelectionSort.sort(arr);
        SelectionSort.sort(list);
        tampil("SELECTION SORT", arr, list);

        arr = DATA.clone();
        list = buatList();
        ShellSort.sort(arr);
        ShellSort.sort(list);
        tampil("SHELL SORT", arr, list);

        arr = DATA.clone();
        list = buatList();
        MergeSort.sort(arr);
        MergeSort.sort(list);
        tampil("MERGE SORT", arr, list);

        arr = DATA.clone();
        list = buatList();
        QuickSort.sort(arr);
        QuickSort.sort(list);
        tampil("QUICK SORT", arr, list);

        double[] pecahan = {3.5, -1.2, 9.9, 0.0};
        QuickSort.sort(pecahan);
        System.out.println("\nDouble     : " + Arrays.toString(pecahan));
    }
}
