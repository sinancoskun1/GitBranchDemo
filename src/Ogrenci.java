public class Ogrenci {

    private String isim;
    private int yas;

    public Ogrenci(String isim, int yas) {
        this.isim = isim;
        this.yas = yas;
    }

    public void bilgileriGoster() {
        System.out.println("İsim: " + isim);
        System.out.println("Öğrenci yaşı: " + yas);
    }
}