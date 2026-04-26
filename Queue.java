class Queue {
    Node front, rear;

    void enqueue(String k, String n, int t) {
        Node newNode = new Node(k, n, t);

        if (rear == null) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        System.out.println("Ditambahkan ke antrian!");
    }

    Node dequeue() {
        if (front == null) return null;

        Node temp = front;
        front = front.next;

        if (front == null) rear = null;

        return temp;
    }

    void tampil() {
        Node temp = front;
        while (temp != null) {
            System.out.println(temp.kode + " - " + temp.nama + " - " + temp.total);
            temp = temp.next;
        }
    }
}