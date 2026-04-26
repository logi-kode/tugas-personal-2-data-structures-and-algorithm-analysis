package stackandqueue;

class Queue {
    Node front, rear;

    void enqueue(String kode, String nama, double total) {
        Node baru = new Node(kode, nama, total);

        if (rear == null) {
            front = rear = baru;
        } else {
            rear.next = baru;
            rear = baru;
        }
        System.out.println("Data ditambahkan ke antrian!");
    }

    Node dequeue() {
        if (front == null) {
            System.out.println("Antrian kosong!");
            return null;
        }

        Node temp = front;
        front = front.next;

        if (front == null) rear = null;

        return temp;
    }

    void tampilkan() {
        Node temp = front;
        while (temp != null) {
            System.out.println(temp.kode + " | " + temp.nama + " | " + temp.total);
            temp = temp.next;
        }
    }
}
