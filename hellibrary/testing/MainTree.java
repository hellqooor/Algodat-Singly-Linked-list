import hellibrary.tree.BinaryTree;

public class MainTree {
    static void tampil(BinaryTree tree) {
        System.out.print("Inorder   : ");
        tree.inorder();
        System.out.print("Preorder  : ");
        tree.preorder();
        System.out.print("Postorder : ");
        tree.postorder();
        System.out.println("Size: " + tree.size() + ", Height: " + tree.height());
    }

    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();
        for (int x : new int[]{50, 30, 70, 20, 40, 60, 80}) tree.insert(x);
        tampil(tree);

        System.out.println("Insert 50 lagi? " + tree.insert(50));
        System.out.println("Cari 60: " + tree.search(60));
        System.out.println("Cari 99: " + tree.search(99));

        System.out.println("\nHapus 20 (daun), 30 (satu anak), 50 (root, dua anak)");
        tree.delete(20);
        tree.delete(30);
        tree.delete(50);
        tampil(tree);
    }
}
