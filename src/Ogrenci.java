public class Ogrenci {

    private String isim;
    private int yas;
    private String bolum;

    public Ogrenci(String isim, int yas) {
        this.isim = isim;
        this.yas = yas;
    }

    public void bilgileriGoster() {
        System.out.println("Öğrencinin tam adı: " + isim);
        System.out.println("Öğrenci yaşı: " + yas);
    }
}