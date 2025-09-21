package bangunruang;
import rumus.perhitungan;
public class BangunRuang {

    public static void main(String[] args) {
        perhitungan rumus = new perhitungan();

        System.out.println("Luas Permukaan Kubus = "+rumus.rumusLuasPermukaan(10));
        System.out.println("Volume kubus = "+rumus.rumusVolume(10));
        System.out.println("Luas Permukaan Balok = "+ rumus.rumusLuasPermukaan(4, 5, 6));
        System.out.println("Volume Balok = "+rumus.rumusVolume(4, 5, 6));
       
        
    }
    
}
