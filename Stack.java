class Stack {
    Node top;

    void push(Node node) {
        node.next = top;
        top = node;
    }

    void tampil() {
        Node temp = top;
        while (temp != null) {
            System.out.println(temp.kode + " - " + temp.nama + " - " + temp.total);
            temp = temp.next;
        }
    }
}