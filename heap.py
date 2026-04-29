class Heap:
    def __init__(self, is_max_heap=True):
        self.heap = []
        self.is_max_heap = is_max_heap

    def insert(self, value):
        self.heap.append(value)
        index = len(self.heap) - 1

        while index > 0:
            parent = (index - 1) // 2
            if self.compare(self.heap[index], self.heap[parent]):
                self.swap(index, parent)
                index = parent
            else:
                break

    def delete(self, value):
        if value not in self.heap:
            print("Value tidak ditemukan!")
            return

        index = self.heap.index(value)
        self.heap[index] = self.heap[-1]
        self.heap.pop()
        self.heapify_down(index)

    def peek(self):
        if not self.heap:
            print("Heap kosong!")
            return None
        return self.heap[0]

    def tampilkan(self):
        if not self.heap:
            print("Heap kosong!")
            return

        print("Tipe:", "Max Heap" if self.is_max_heap else "Min Heap")
        print("Isi Heap:", self.heap)

    def heapify_down(self, index):
        size = len(self.heap)

        while True:
            left = 2 * index + 1
            right = 2 * index + 2
            target = index

            if left < size and self.compare(self.heap[left], self.heap[target]):
                target = left

            if right < size and self.compare(self.heap[right], self.heap[target]):
                target = right

            if target != index:
                self.swap(index, target)
                index = target
            else:
                break

    def compare(self, child, parent):
        return child > parent if self.is_max_heap else child < parent

    def swap(self, i, j):
        self.heap[i], self.heap[j] = self.heap[j], self.heap[i]


# ===== PROGRAM UTAMA =====
def main():
    print("=== PILIH JENIS HEAP ===")
    print("1. Max Heap")
    print("2. Min Heap")
    pilihan = int(input("Pilihan: "))

    heap = Heap(pilihan == 1)

    while True:
        print("\n=== MENU ===")
        print("1. Insert")
        print("2. Delete")
        print("3. Peek")
        print("4. Tampilkan")
        print("5. Keluar")

        menu = int(input("Pilih menu: "))

        if menu == 1:
            val = int(input("Masukkan nilai: "))
            heap.insert(val)
            print("Berhasil insert!")

        elif menu == 2:
            val = int(input("Masukkan nilai yang ingin dihapus: "))
            heap.delete(val)

        elif menu == 3:
            top = heap.peek()
            if top is not None:
                print("Elemen puncak:", top)

        elif menu == 4:
            heap.tampilkan()

        elif menu == 5:
            print("Keluar program...")
            break

        else:
            print("Menu tidak valid!")


if __name__ == "__main__":
    main()