package MuhammadMarshalOmarFarras_68058_UAS_OOP_ALEN;

import java.util.*;
import java.time.*;
import java.io.*;

public class Marshal_Main_ALEN {

    private Scanner scanner = new Scanner(System.in);
    private List<Marshal_Item_ALEN> items = new ArrayList<>();
    private List<Marshal_Invoice_ALEN> invoices = new ArrayList<>();

    public static void main(String[] args) {
        new Marshal_Main_ALEN().mainMenu();
    }

    public void seedItems() {
        Marshal_Merchandise_ALEN m1 = new Marshal_Merchandise_ALEN();
        m1.setId(1);
        m1.setName("Kaos Teater");
        m1.setPrice(100000.0);
        m1.setStock(20);
        m1.setCategory("Merchandise");
        m1.setType("Kaos");

        Marshal_Recording_ALEN r1 = new Marshal_Recording_ALEN();
        r1.setId(2);
        r1.setName("Rekaman Drama Digital");
        r1.setPrice(50000.0);
        r1.setStock(50);
        r1.setCategory("Recording");
        r1.setDurationInMinutes(120);

        Marshal_Ticket_ALEN t1 = new Marshal_Ticket_ALEN();
        t1.setId(3);
        t1.setName("Tiket VIP");
        t1.setPrice(200000.0);
        t1.setStock(10);
        t1.setCategory("Ticket");
        t1.setValidUntil(LocalDate.now().plusDays(7));

        items.add(m1);
        items.add(r1);
        items.add(t1);
    }

    public void saveItemsToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter("Items.txt"))) {
            for (Marshal_Item_ALEN item : items) pw.println(item.printDetails());
        } catch (Exception e) {
            System.out.println("Error saving items.");
        }
    }

    public void saveInvoicesToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter("Report.txt"))) {
            for (Marshal_Invoice_ALEN inv : invoices) pw.println(inv.printDetails());
        } catch (Exception e) {
            System.out.println("Error saving report.");
        }
    }

    public void mainMenu() {
        seedItems();

        while (true) {
            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. Lihat Item");
            System.out.println("2. Tambah Item");
            System.out.println("3. Edit Item");
            System.out.println("4. Hapus Item");
            System.out.println("5. Cari Item");
            System.out.println("6. Beli Item");
            System.out.println("7. Lihat Invoice");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");

            String p = scanner.nextLine();

            if (p.equals("1")) printItems();
            else if (p.equals("2")) addItemMenu();
            else if (p.equals("3")) editItemMenu();
            else if (p.equals("4")) deleteItemMenu();
            else if (p.equals("5")) searchItems();
            else if (p.equals("6")) buyItems();
            else if (p.equals("7")) printInvoices();
            else if (p.equals("0")) break;
            else System.out.println("Pilihan tidak valid.");
        }
    }

    public void printItems() {
        for (Marshal_Item_ALEN item : items)
            System.out.println(item.printDetails());
        saveItemsToFile();
    }

    public Marshal_Item_ALEN getItemById(Integer id) {
        for (Marshal_Item_ALEN item : items)
            if (item.getId().equals(id)) return item;
        return null;
    }

    public void addItemMenu() {
        System.out.println("Fitur tambah item belum ditambahkan (optional).");
    }

    public void editItemMenu() {
        System.out.println("Fitur edit item belum ditambahkan (optional).");
    }

    public void deleteItemMenu() {
        System.out.print("Masukkan ID item: ");
        int id = Integer.parseInt(scanner.nextLine());

        Marshal_Item_ALEN found = getItemById(id);
        if (found != null) {
            items.remove(found);
            System.out.println("Item berhasil dihapus.");
        } else {
            System.out.println("Item tidak ditemukan.");
        }
    }

    public void searchItems() {
        System.out.print("Masukkan nama item: ");
        String name = scanner.nextLine();

        for (Marshal_Item_ALEN item : items)
            if (item.getName().toLowerCase().contains(name.toLowerCase()))
                System.out.println(item.printDetails());
    }

    public void buyItems() {
        System.out.print("ID item: ");
        int id = Integer.parseInt(scanner.nextLine());
        Marshal_Item_ALEN found = getItemById(id);

        if (found == null) {
            System.out.println("Item tidak ditemukan.");
            return;
        }

        System.out.print("Qty: ");
        int qty = Integer.parseInt(scanner.nextLine());

        if (qty > found.getStock()) {
            System.out.println("Stok tidak cukup.");
            return;
        }

        double subTotal = found.getPrice() * qty;
        double discount = found.countDiscount(qty);
        double total = subTotal - discount;

        found.minusStock(qty);

        Marshal_Invoice_ALEN invoice =
            new Marshal_Invoice_ALEN(found, qty, total, LocalDate.now());
        invoices.add(invoice);

        saveInvoicesToFile();

        System.out.println("Transaksi berhasil. Total = " + total);
    }

    public void printInvoices() {
        for (Marshal_Invoice_ALEN inv : invoices)
            System.out.println(inv.printDetails());
    }
}
