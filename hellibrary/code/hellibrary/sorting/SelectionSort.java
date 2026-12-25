package hellibrary.sorting;

import hellibrary.linkedlist.Linklist;
import hellibrary.linkedlist.Node;

public class SelectionSort {
    public static void sort(Linklist list) {
        Node current = list.getHead();
        while (current != null) {
            Node minNode = current;
            Node r = current.nextNode;
            while (r != null) {
                Comparable minVal = (Comparable) minNode.stuff;
                Comparable rVal = (Comparable) r.stuff;
                if (rVal.compareTo(minVal) < 0) {
                    minNode = r;
                }
                r = r.nextNode;
            }
            if (minNode != current) {
                Object temp = current.stuff;
                current.stuff = minNode.stuff;
                minNode.stuff = temp;
            }
            current = current.nextNode;
        }
    }
    public static void sort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIdx]) minIdx = j;
            }
            int temp = arr[minIdx];
            arr[minIdx] = arr[i];
            arr[i] = temp;
        }
    }
    public static void sort(float[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIdx]) minIdx = j;
            }
            float temp = arr[minIdx];
            arr[minIdx] = arr[i];
            arr[i] = temp;
        }
    }
    public static void sort(double[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIdx]) minIdx = j;
            }
            double temp = arr[minIdx];
            arr[minIdx] = arr[i];
            arr[i] = temp;
        }
    }
}
