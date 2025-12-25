public class Car extends Vehicle {
    // Aracın kapı sayısını tutan özel bir değişken.
    private int numberOfDoors;

    // Car sınıfının yapıcı metodu (constructor).
    // Parametreler:
    // - name: Aracın adı.
    // - wheels: Aracın tekerlek sayısı.
    // - numberOfDoors: Aracın kapı sayısı.
    public Car(String name, int wheels, int numberOfDoors) {
        // Üst sınıf (Vehicle) yapıcısını çağırarak name ve wheels özelliklerini başlatıyoruz.
        super(name, wheels);
        // numberOfDoors özelliğini başlatıyoruz.
        this.numberOfDoors = numberOfDoors;
    }

    // Aracın korna çalmasını simüle eden bir metot.
    public void honk() {
        // Aracın adıyla birlikte kornanın sesi ekrana yazdırılıyor.
        System.out.println(name + " is honking: Beep! Beep!");
    }

    // Aracın detaylarını ekrana yazdıran metot.
    @Override
    public void showDetails() {
        // Aracın adı, tekerlek sayısı ve kapı sayısı ekrana yazdırılıyor.
        System.out.println("Car [Name: " + name + ", Wheels: " + wheels + ", Doors: " + numberOfDoors + "]");
    }
}