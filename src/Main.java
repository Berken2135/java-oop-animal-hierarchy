//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.ArrayList;
import java.util.List;


public class Main {
    public static void main(String[] args) {
        // Hayvan nesnelerini oluşturuyoruz.
        Dog dog = new Dog("Buddy", 3, 30.5, 152.5); // Bir köpek nesnesi oluşturuluyor.
        Cat cat = new Cat("Whiskers", 2, 15.7, 120.5); // Bir kedi nesnesi oluşturuluyor.
        Bird bird = new Bird("Chirpy", 1, 4.8, 15.9); // Bir kuş nesnesi oluşturuluyor.

        // Araç nesnelerini oluşturuyoruz.
        Vehicle car = new Car("Sedan", 4, 4); // Bir araba nesnesi oluşturuluyor.
        Vehicle bike = new Bike("Mountain Bike", 2, true); // Bir bisiklet nesnesi oluşturuluyor.
        Vehicle truck = new Truck("Freightliner", 6, 15); // Bir kamyon nesnesi oluşturuluyor.

        // Hayvan bilgilerini gösterme ve işlevlerini çağırma.
        dog.displayInfo(); // Köpeğin bilgileri gösteriliyor.
        dog.makeSound(); // Köpeğin sesi çıkartılıyor.
        dog.play(); // Köpek oyun oynuyor.
        dog.feed(); // Köpek besleniyor.

        cat.displayInfo(); // Kedinin bilgileri gösteriliyor.
        cat.makeSound(); // Kedinin sesi çıkartılıyor.
        cat.play(); // Kedi oyun oynuyor.
        cat.feed(); // Kedi besleniyor.

        bird.displayInfo(); // Kuşun bilgileri gösteriliyor.
        bird.makeSound(); // Kuşun sesi çıkartılıyor.
        bird.fly(); // Kuş uçuyor.

        // Zoo sınıfını kullanma.
        Zoo zoo = new Zoo(); // Bir hayvanat bahçesi nesnesi oluşturuluyor.
        zoo.visitAnimal(dog); // Hayvanat bahçesi köpeği ziyaret ediyor.
        zoo.visitAnimal(cat); // Hayvanat bahçesi kediyi ziyaret ediyor.
        zoo.visitAnimal(bird); // Hayvanat bahçesi kuşu ziyaret ediyor.

        // Dinamik metot dağıtımı (Dynamic Method Dispatch).
        zoo.doAction(dog); // Köpek için bir işlem yapılıyor.
        zoo.doAction(cat); // Kedi için bir işlem yapılıyor.
        zoo.doAction(bird); // Kuş için bir işlem yapılıyor.

        // Polimorfik bir hayvan koleksiyonu.
        List<Animal> animals = new ArrayList<>(); // Hayvanlar için bir liste oluşturuluyor.
        animals.add(dog); // Köpek listeye ekleniyor.
        animals.add(cat); // Kedi listeye ekleniyor.
        animals.add(bird); // Kuş listeye ekleniyor.

        System.out.println("\nAnimal sounds in the zoo:");
        for (Animal animal : animals) {
            animal.makeSound(); // Her hayvanın sesi çıkartılıyor.
            System.out.println(animal.getHeight()); // Her hayvanın yüksekliği gösteriliyor.
        }

        // Polimorfik bir araç koleksiyonu.
        List<Vehicle> vehicles = new ArrayList<>(); // Araçlar için bir liste oluşturuluyor.
        vehicles.add(car); // Araba listeye ekleniyor.
        vehicles.add(bike); // Bisiklet listeye ekleniyor.
        vehicles.add(truck); // Kamyon listeye ekleniyor.

        for (Vehicle vehicle : vehicles) {
            vehicle.startEngine(); // Her aracın motoru çalıştırılıyor.
            vehicle.showDetails(); // Araç detayları gösteriliyor.

            // Özel davranışlar için polimorfizm kullanımı.
            if (vehicle instanceof Car) {
                ((Car) vehicle).honk(); // Araba kornası çalıyor.
            } else if (vehicle instanceof Bike) {
                ((Bike) vehicle).ringBell(); // Bisiklet zili çalıyor.
            } else if (vehicle instanceof Truck) {
                ((Truck) vehicle).load(); // Kamyon yükleme yapıyor.
            }

            System.out.println(); // Bir satır boşluk ekleniyor.
        }
    }
}