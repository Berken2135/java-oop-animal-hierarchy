public class Truck extends Vehicle {
    // Kamyonun taşıma kapasitesini (ton cinsinden) tutan özel bir değişken.
    private int loadCapacity;

    // Truck sınıfının yapıcı metodu (constructor).
    // Parametreler:
    // - name: Kamyonun adı.
    // - wheels: Kamyonun tekerlek sayısı.
    // - loadCapacity: Kamyonun taşıma kapasitesi (ton).
    public Truck(String name, int wheels, int loadCapacity) {
        // Üst sınıf (Vehicle) yapıcısını çağırarak name ve wheels özelliklerini başlatıyoruz.
        super(name, wheels);
        // loadCapacity özelliğini başlatıyoruz.
        this.loadCapacity = loadCapacity;
    }

    // Kamyonun yükleme işlemini simüle eden bir metot.
    public void load() {
        // Kamyonun adı ve taşıma kapasitesi bilgisi ile yükleme mesajı ekrana yazdırılıyor.
        System.out.println(name + " is loading cargo of " + loadCapacity + " tons.");
    }

    // Kamyonun detaylarını ekrana yazdıran metot.
    @Override
    public void showDetails() {
        // Kamyonun adı, tekerlek sayısı ve taşıma kapasitesi ekrana yazdırılıyor.
        System.out.println("Truck [Name: " + name + ", Wheels: " + wheels + ", Load Capacity: " + loadCapacity + " tons]");
    }
}