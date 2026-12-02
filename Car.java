public class Car {
    // özellikleri
    String marka;
    int yas;
    int hiz;
    String renk;
    // methodları
     void hizArttir(int deger){
        hiz = hiz + deger;
    }

    public static void main(String[] args) {

        // nesne oluşturduk
        Car araba1 = new Car();
        araba1.marka = "Golf";
        araba1.yas = 16 ;
        araba1.hiz = 0;
        System.out.println("Benim arabamın  hızı: "+araba1.hiz);
        System.out.println("Benim arabam: "+araba1.marka);
        System.out.println("Benim arabamın  yaşı: "+araba1.yas);
        //nesnenin methodunu çağırdık
        araba1.hizArttir(30);
        System.out.println("Benim arabamın  hızı: "+araba1.hiz);

}
}