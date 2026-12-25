package hellibrary.sorting;

import hellibrary.linkedlist.Linklist;
import hellibrary.linkedlist.Node;

public class InsertionSort {
    public static void sort(Linklist list) {
        if (list.getHead() == null) return;
        Node sorted = null;
        Node current = list.getHead();
        while (current != null) {
            Node nextNode = current.nextNode;
            Comparable currVal = (Comparable) current.stuff;
            if (sorted == null || ((Comparable) sorted.stuff).compareTo(currVal) > 0) {
                current.nextNode = sorted;
                sorted = current;
            } else {
                Node temp = sorted;
                while (temp.nextNode != null && ((Comparable) temp.nextNode.stuff).compareTo(currVal) <= 0) {
                    temp = temp.nextNode;
                }
                current.nextNode = temp.nextNode;
                temp.nextNode = current;
            }
            current = nextNode;
        }
        list.setHead(sorted);
    }
    public static void sort(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }
    public static void sort(float[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            float key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }
    public static void sort(double[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            double key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }
}
