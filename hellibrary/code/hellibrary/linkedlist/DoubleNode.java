package hellibrary.linkedlist;

public class DoubleNode {
    public DoubleNode nextNode = null;
    public DoubleNode prevNode = null;
    public Object stuff;

    public DoubleNode(Object input) {
        this.stuff = input;
    }
}
