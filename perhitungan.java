package rumus;

public class perhitungan {
  int luasPermukaan, volume;

public int rumusLuasPermukaan(int sisi){
    luasPermukaan = 6*sisi*sisi;
    return luasPermukaan;
}  
public int rumusLuasPermukaan(int panjang,int lebar, int tinggi){
    luasPermukaan = ((panjang*lebar)+(panjang*tinggi)+(lebar*tinggi))*2;
    return luasPermukaan;
}  

public int rumusVolume(int sisi){
    volume = sisi*sisi*sisi;
    return volume;
}  

public int rumusVolume(int panjang,int lebar, int tinggi ){
    volume = panjang * lebar * tinggi;
    return volume;
}  

}
