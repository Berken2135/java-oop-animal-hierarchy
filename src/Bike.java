public class Bike extends Vehicle {
    // Bisikletin taşıyıcıya (sepet veya çanta yeri) sahip olup olmadığını belirten özel bir değişken.
    private boolean hasCarrier;

    // Bike sınıfının yapıcı metodu (constructor).
    // Parametreler:
    // - name: Bisikletin adı.
    // - wheels: Bisikletin tekerlek sayısı.
    // - hasCarrier: Taşıyıcı var mı? (true/false)
    public Bike(String name, int wheels, boolean hasCarrier) {
        // Üst sınıf (Vehicle) yapıcısını çağırarak name ve wheels değişkenlerini başlatıyoruz.
        super(name, wheels);
        // hasCarrier değişkenini başlatıyoruz.
        this.hasCarrier = hasCarrier;
    }

    // Bisikletin zil çalmasını simüle eden bir metot.
    public void ringBell() {
        // Bisikletin adıyla birlikte zil çalma mesajını ekrana yazdırıyoruz.
        System.out.println(name + " is ringing the bell: Ding! Ding!");
    }

    // Bisikletin detaylarını gösteren metot.
    @Override
    public void showDetails() {
        // Bisikletin adını, tekerlek sayısını ve taşıyıcıya sahip olup olmadığını ekrana yazdırıyoruz.
        System.out.println("Bike [Name: " + name + ", Wheels: " + wheels + ", Has Carrier: " + hasCarrier + "]");
    }
}