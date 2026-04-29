import java.util.ArrayList;
import java.util.Scanner;

class Heap {
    ArrayList<Integer> heap;
    boolean isMaxHeap;

    Heap(boolean isMaxHeap) {
        this.heap = new ArrayList<>();
        this.isMaxHeap = isMaxHeap;
    }

    void insert(int value) {
        heap.add(value);
        int index = heap.size() - 1;

        while (index > 0) {
            int parent = (index - 1) / 2;
            if (compare(heap.get(index), heap.get(parent))) {
                swap(index, parent);
                index = parent;
            } else break;
        }
    }

    void delete(int value) {
        int index = heap.indexOf(value);
        if (index == -1) {
            System.out.println("Value tidak ditemukan!");
            return;
        }

        heap.set(index, heap.get(heap.size() - 1));
        heap.remove(heap.size() - 1);
        heapifyDown(index);
    }

    int peek() {
        if (heap.isEmpty()) {
            System.out.println("Heap kosong!");
            return -1;
        }
        return heap.get(0);
    }

    void tampilkan() {
        if (heap.isEmpty()) {
            System.out.println("Heap kosong!");
            return;
        }

        System.out.print("Isi Heap: ");
        for (int val : heap) {
            System.out.print(val + " ");
        }
        System.out.println();
    }

    void heapifyDown(int index) {
        int size = heap.size();

        while (true) {
            int left = 2 * index + 1;
            int right = 2 * index + 2;
            int target = index;

            if (left < size && compare(heap.get(left), heap.get(target))) {
                target = left;
            }

            if (right < size && compare(heap.get(right), heap.get(target))) {
                target = right;
            }

            if (target != index) {
                swap(index, target);
                index = target;
            } else break;
        }
    }

    boolean compare(int child, int parent) {
        return isMaxHeap ? child > parent : child < parent;
    }

    void swap(int i, int j) {
        int temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }
}

public class heap {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== PILIH JENIS HEAP ===");
        System.out.println("1. Max Heap");
        System.out.println("2. Min Heap");
        System.out.print("Pilihan: ");
        int pilihanHeap = input.nextInt();

        Heap heap = new Heap(pilihanHeap == 1);

        int menu;
        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Insert");
            System.out.println("2. Delete");
            System.out.println("3. Peek");
            System.out.println("4. Tampilkan");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            menu = input.nextInt();

            switch (menu) {
                case 1:
                    System.out.print("Masukkan nilai: ");
                    int val = input.nextInt();
                    heap.insert(val);
                    System.out.println("Berhasil insert!");
                    break;

                case 2:
                    System.out.print("Masukkan nilai yang ingin dihapus: ");
                    int del = input.nextInt();
                    heap.delete(del);
                    break;

                case 3:
                    int top = heap.peek();
                    if (top != -1)
                        System.out.println("Elemen puncak: " + top);
                    break;

                case 4:
                    heap.tampilkan();
                    break;

                case 5:
                    System.out.println("Keluar program...");
                    break;

                default:
                    System.out.println("Menu tidak valid!");
            }

        } while (menu != 5);

        input.close();
    }
}