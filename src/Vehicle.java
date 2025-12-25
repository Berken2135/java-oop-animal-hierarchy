public abstract class Vehicle {
    // Tüm araçların adını tutan bir değişken.
    public String name;

    // Tüm araçların tekerlek sayısını tutan bir değişken.
    public int wheels;

    // Vehicle sınıfının yapıcı metodu (constructor).
    // Parametreler:
    // - name: Aracın adı.
    // - wheels: Aracın tekerlek sayısı.
    public Vehicle(String name, int wheels) {
        // Aracın adını ve tekerlek sayısını başlatıyoruz.
        this.name = name;
        this.wheels = wheels;
    }

    // Tüm araçlar için ortak olan motor başlatma işlemini gerçekleştiren bir metot.
    public void startEngine() {
        // Aracın adıyla birlikte motorun başlatıldığı mesajı ekrana yazdırılıyor.
        System.out.println(name + " engine started.");
    }

    // Alt sınıflar tarafından uygulanması gereken soyut bir metot.
    // Her alt sınıf aracın detaylarını kendi türüne göre gösterecektir.
    public abstract void showDetails();
}