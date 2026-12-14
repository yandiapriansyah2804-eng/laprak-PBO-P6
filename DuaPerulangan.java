package pertemuan6;

public class DuaPerulangan {
    public static void main(String[] args) {
        int[] age = {12, 4, 5, 2, 6};

        System.out.println("=== Pakai for biasa ===");
        for (int i = 0; i < age.length; i++) {
            System.out.println(age[i]);
        }

        System.out.println("\n=== Pakai foreach ===");
        for (int umur : age) {
            System.out.println(umur);
        }
    }
}