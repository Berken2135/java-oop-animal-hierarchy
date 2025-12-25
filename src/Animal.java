
abstract class Animal {
    // Hayvanın temel özelliklerini tanımlıyoruz.
    String name; // Hayvanın ismi.
    int age; // Hayvanın yaşı.
    double weight; // Hayvanın ağırlığı.
    double height; // Hayvanın yüksekliği.

    // Tüm hayvan türlerinin toplam sayısını tutan statik bir değişken.
    private static int speciesCount = 0;

    // Ana constructor (isim, yaş, ağırlık ve yükseklik ile başlatma).
    public Animal(String name, int age, double weight, double height) {
        this.name = name;
        this.age = age;
        this.weight = weight;
        this.height = height;
        speciesCount++; // Yeni bir hayvan oluşturulduğunda toplam sayıyı artırıyoruz.
    }

    // Overloaded constructor (sadece isim ve yaş ile başlatma).
    public Animal(String name, int age) {
        this(name, age, 0.0, 0.0); // Varsayılan ağırlık ve yükseklik 0.0 olarak ayarlanır.
    }

    // Ağırlık değerini almak için getter metodu.
    public double getWeight() {
        return weight;
    }

    // Ağırlık değerini ayarlamak için setter metodu.
    public void setWeight(double weight) {
        this.weight = weight;
    }

    // Yükseklik değerini almak için getter metodu.
    public double getHeight() {
        return height;
    }

    // Yükseklik değerini ayarlamak için setter metodu.
    public void setHeight(double height) {
        this.height = height;
    }

    // Soyut (abstract) bir metot. Alt sınıflar bu metodu kendilerine uygun şekilde doldurmalıdır.
    public abstract void makeSound(); // Hayvanın sesi.

    // Hayvanın temel bilgilerini ekrana yazdıran metot.
    public void displayInfo() {
        System.out.println("Name: " + name + ", Age: " + age + ", Weight: " + weight + ", Height: " + height);
    }

    // Toplam hayvan türü sayısını döndüren statik metot.
    public static int getSpeciesCount() {
        return speciesCount;
    }

    // Hayvanın bilgilerini döndüren bir metot.
    public String getInfo() {
        return "Name: " + name + ", Age: " + age + ", Weight: " + weight + ", Height: " + height;
    }

    // Hayvanın yemek yemesini simüle eden metot. Yemek bulunamazsa özel bir istisna atılır.
    public void eat() throws FoodNotAvailableException {
        throw new FoodNotAvailableException(name + " couldn't find any food to eat!");
    }
}

// Yemek bulunamadığında atılacak özel istisna sınıfı.
