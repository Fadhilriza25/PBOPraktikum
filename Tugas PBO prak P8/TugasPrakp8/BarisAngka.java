
package TugasPrakp8;

public class BarisAngka {

    void tampilkanBarisan(int[] angka) {

        System.out.println("Barisan angka:");

        for (int i = 0; i < angka.length; i++) {
            System.out.print(angka[i]);

            if (i < angka.length - 1) {
                System.out.print(", ");
            }
        }

        System.out.println();
    }

    // Mengubah isi array melalui referensinya
    void hitungBarisan(int[] angka) {

        for (int i = 1; i < angka.length; i++) {
            angka[i] = angka[i - 1] * 2;
        }
    }
}



