package Hashing;

public class Hashmapll {

    // Node of Linked List
    class Node {
        int key;
        int value;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
            this.next = null;
        }
    }

    Node[] buckets;
    int size;

    // Constructor
    Hashmapll() {
        size = 10;
        buckets = new Node[size];
    }

    // Hash Function
    public int hash(int key) {
        return Math.floorMod(key, size);
    }

    // Insert or Update
    public void put(int key, int value) {
        int index = hash(key);
        Node head = buckets[index];

        while (head != null) {
            if (head.key == key) {
                head.value = value;
                return;
            }
            head = head.next;
        }

        Node newNode = new Node(key, value);
        newNode.next = buckets[index];
        buckets[index] = newNode;
    }

    // Get value
    public int get(int key) {
        int index = hash(key);
        Node temp = buckets[index];

        while (temp != null) {
            if (temp.key == key) {
                return temp.value;
            }
            temp = temp.next;
        }

        return -1;
    }

    // Remove key
    public void remove(int key) {
        int index = hash(key);
        Node temp = buckets[index];
        Node prev = null;

        while (temp != null) {
            if (temp.key == key) {
                if (prev == null) {
                    buckets[index] = temp.next;
                } else {
                    prev.next = temp.next;
                }
                return;
            }

            prev = temp;
            temp = temp.next;
        }
    }

    // Display HashMap
    public void display() {
        for (int i = 0; i < size; i++) {
            Node temp = buckets[i];

            if (temp != null) {
                System.out.print("Bucket " + i + ": ");

                while (temp != null) {
                    System.out.print("(" + temp.key + "," + temp.value + ") -> ");
                    temp = temp.next;
                }

                System.out.println("NULL");
            }
        }
    }

    // Main method
    public static void main(String[] args) {

        Hashmapll map = new Hashmapll();

        map.put(1, 100);
        map.put(2, 200);
        map.put(12, 300);
        map.put(22, 400);

        System.out.println("Value of key 12: " + map.get(12));

        System.out.println("\nHashMap:");
        map.display();

        map.remove(12);

        System.out.println("\nAfter removing key 12:");
        map.display();
    }
}

