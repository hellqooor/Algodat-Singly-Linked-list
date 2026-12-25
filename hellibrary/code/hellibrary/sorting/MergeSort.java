package hellibrary.sorting;

import hellibrary.linkedlist.Linklist;
import hellibrary.linkedlist.Node;

public class MergeSort {

    public static void sort(Linklist list) {
        list.setHead(mergeSortRec(list.getHead()));
    }
    private static Node mergeSortRec(Node h) {
        if (h == null || h.nextNode == null) return h;
        Node middle = getMiddle(h);
        Node nextOfMiddle = middle.nextNode;
        middle.nextNode = null;

        Node left = mergeSortRec(h);
        Node right = mergeSortRec(nextOfMiddle);

        return sortedMerge(left, right);
    }
    private static Node getMiddle(Node h) {
        if (h == null) return h;
        Node slow = h, fast = h;
        while (fast.nextNode != null && fast.nextNode.nextNode != null) {
            slow = slow.nextNode;
            fast = fast.nextNode.nextNode;
        }
        return slow;
    }
    private static Node sortedMerge(Node a, Node b) {
        Node dummy = new Node(null);
        Node last = dummy;
        while (a != null && b != null) {
            Comparable valA = (Comparable) a.stuff;
            if (valA.compareTo(b.stuff) <= 0) {
                last.nextNode = a;
                a = a.nextNode;
            } else {
                last.nextNode = b;
                b = b.nextNode;
            }
            last = last.nextNode;
        }
        last.nextNode = (a != null) ? a : b;
        return dummy.nextNode;
    }
    public static void sort(int[] arr) {
        sortInt(arr, 0, arr.length - 1);
    }
    private static void sortInt(int[] arr, int l, int r) {
        if (l < r) {
            int m = l + (r - l) / 2;
            sortInt(arr, l, m);
            sortInt(arr, m + 1, r);
            mergeInt(arr, l, m, r);
        }
    }
    private static void mergeInt(int[] arr, int l, int m, int r) {
        int n1 = m - l + 1, n2 = r - m;
        int[] L = new int[n1], R = new int[n2];
        System.arraycopy(arr, l, L, 0, n1);
        System.arraycopy(arr, m + 1, R, 0, n2);
        int i = 0, j = 0, k = l;
        while (i < n1 && j < n2) arr[k++] = (L[i] <= R[j]) ? L[i++] : R[j++];
        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }
    public static void sort(float[] arr) {
        sortFloat(arr, 0, arr.length - 1);
    }
    private static void sortFloat(float[] arr, int l, int r) {
        if (l < r) {
            int m = l + (r - l) / 2;
            sortFloat(arr, l, m);
            sortFloat(arr, m + 1, r);
            mergeFloat(arr, l, m, r);
        }
    }
    private static void mergeFloat(float[] arr, int l, int m, int r) {
        int n1 = m - l + 1, n2 = r - m;
        float[] L = new float[n1], R = new float[n2];
        System.arraycopy(arr, l, L, 0, n1);
        System.arraycopy(arr, m + 1, R, 0, n2);
        int i = 0, j = 0, k = l;
        while (i < n1 && j < n2) arr[k++] = (L[i] <= R[j]) ? L[i++] : R[j++];
        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }
    public static void sort(double[] arr) {
        sortDouble(arr, 0, arr.length - 1);
    }
    private static void sortDouble(double[] arr, int l, int r) {
        if (l < r) {
            int m = l + (r - l) / 2;
            sortDouble(arr, l, m);
            sortDouble(arr, m + 1, r);
            mergeDouble(arr, l, m, r);
        }
    }
    private static void mergeDouble(double[] arr, int l, int m, int r) {
        int n1 = m - l + 1, n2 = r - m;
        double[] L = new double[n1], R = new double[n2];
        System.arraycopy(arr, l, L, 0, n1);
        System.arraycopy(arr, m + 1, R, 0, n2);
        int i = 0, j = 0, k = l;
        while (i < n1 && j < n2) arr[k++] = (L[i] <= R[j]) ? L[i++] : R[j++];
        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }
}
