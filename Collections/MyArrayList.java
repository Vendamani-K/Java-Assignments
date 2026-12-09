package Collections;

public class MyArrayList {
    

    // 1. Create our own ArrayList using a plain array
    private int[] arr;
    private int size;

    public MyArrayList() {
        arr = new int[10];
        size = 0;
    }

    // 2. Add an element
    public void add(int value) {
        if (size == arr.length) {
            System.out.println("Array is full!");
            return;
        }

        arr[size] = value;
        size++;
    }

    // 3. Find the index of an element
    public int indexOf(int value) {
        for (int i = 0; i < size; i++) {
            if (arr[i] == value) {
                return i;
            }
        }

        return -1;
    }

    // 4. Check whether an element exists
    public boolean contains(int value) {
        return indexOf(value) != -1;
    }

    // 5. Add all elements from another array
    public void addAll(int[] values) {
        for (int value : values) {
            add(value);
        }
    }

    // Display elements for testing
    public void print() {
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    // Test our methods
    public static void main(String[] args) {
        MyArrayList list = new MyArrayList();

        // Test add()
        list.add(10);
        list.add(20);
        list.add(30);

        System.out.print("After add(): ");
        list.print();

        // Test indexOf()
        System.out.println("Index of 20: " + list.indexOf(20));
        System.out.println("Index of 50: " + list.indexOf(50));

        // Test contains()
        System.out.println("Contains 30: " + list.contains(30));
        System.out.println("Contains 50: " + list.contains(50));

        // Test addAll()
        int[] numbers = {40, 50, 60};
        list.addAll(numbers);

        System.out.print("After addAll(): ");
        list.print();
    }
}

