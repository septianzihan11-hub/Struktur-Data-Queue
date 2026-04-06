class Antrian {
    int nomor;
    String nama;

    Antrian(int nomor, String nama) {
        this.nomor = nomor;
        this.nama = nama;
    }
}

class Node {
    Antrian data;
    Node next;

    Node(Antrian data) {
        this.data = data;
        this.next = null;
    }
}

class myQueue {
    private Node front;
    private Node rear;
    private int currSize;
    private int nomorCounter = 1;

    public myQueue() {
        currSize = 0;
        front = rear = null;
    }

    public boolean isEmpty() {
        return front == null;
    }

    public void enqueue(String nama) {
        Antrian antrianBaru = new Antrian(nomorCounter++, nama);
        Node new_node = new Node(antrianBaru);

        if (isEmpty()) {
            front = rear = new_node;
        } else {
            rear.next = new_node;
            rear = new_node;
        }
        currSize++;
    }

    public Antrian dequeue() {
        if (isEmpty()) {
            System.out.println("Antrian Kosong");
            return null;
        }

        Node temp = front;
        Antrian removedData = temp.data;
        front = front.next;

        if (front == null)
            rear = null;

        currSize--;
        return removedData;
    }

    public Antrian getFront() {
        if (isEmpty()) {
            System.out.println("Antrian Kosong");
            return null;
        }
        return front.data;
    }

    public int size() {
        return currSize;
    }

    public String display() {
        if (isEmpty())
            return "Antrian Kosong";

        StringBuilder sb = new StringBuilder();
        Node temp = front;

        while (temp != null) {
            sb.append(temp.data.nomor)
                    .append(" - ")
                    .append(temp.data.nama)
                    .append("\n");
            temp = temp.next;
        }
        return sb.toString();
    }
}

public class Main {
    public static void main(String[] args) {
        new GUI().setVisible(true);
    }
}