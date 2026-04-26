import java.util.Scanner;

class NodeKasir {
    String nomor;
    String nama;
    int total;
    NodeKasir next;

    NodeKasir(String nomor, String nama, int total) {
        this.nomor = nomor;
        this.nama = nama;
        this.total = total;
        this.next = null;
    }
}

class QueueKasir {
    NodeKasir front, rear;

    void enqueue(String nomor, String nama, int total) {
        NodeKasir baru = new NodeKasir(nomor, nama, total);

        if (rear == null) {
            front = rear = baru;
        } else {
            rear.next = baru;
            rear = baru;
        }

        System.out.println("Data pelanggan ditambahkan ke antrian!");
    }

    NodeKasir dequeue() {
        if (front == null) {
            System.out.println("Antrian kosong!");
            return null;
        }

        NodeKasir temp = front;
        front = front.next;

        if (front == null) rear = null;

        return temp;
    }

    void tampilkan() {
        NodeKasir temp = front;
        while (temp != null) {
            System.out.println(temp.nomor + " - " + temp.nama + " - " + temp.total);
            temp = temp.next;
        }
    }
}

class StackKasir {
    NodeKasir top;

    void push(NodeKasir data) {
        data.next = top;
        top = data;
    }

    void tampilkan() {
        NodeKasir temp = top;
        System.out.println("Riwayat Transaksi:");
        while (temp != null) {
            System.out.println(temp.nomor + " - " + temp.nama + " - " + temp.total);
            temp = temp.next;
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        QueueKasir queue = new QueueKasir();
        StackKasir stack = new StackKasir();
        int pilih;

        do {
            System.out.println("\n=== SISTEM KASIR TOKO ===");
            System.out.println("1. Tambah Antrian");
            System.out.println("2. Layani Pelanggan");
            System.out.println("3. Tampilkan Antrian");
            System.out.println("4. Lihat Riwayat");
            System.out.println("5. Keluar");
            System.out.print("Pilih: ");
            pilih = sc.nextInt();
            sc.nextLine();

            switch (pilih) {
                case 1:
                    System.out.print("Nomor: ");
                    String nomor = sc.nextLine();
                    System.out.print("Nama: ");
                    String nama = sc.nextLine();
                    System.out.print("Total: ");
                    int total = sc.nextInt();
                    queue.enqueue(nomor, nama, total);
                    break;

                case 2:
                    NodeKasir data = queue.dequeue();
                    if (data != null) {
                        System.out.println("Melayani " + data.nomor + " (" + data.nama + ")");
                        stack.push(data);
                    }
                    break;

                case 3:
                    queue.tampilkan();
                    break;

                case 4:
                    stack.tampilkan();
                    break;

            }
        } while (pilih != 5);
    }
}