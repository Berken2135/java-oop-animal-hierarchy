class Cat extends Animal implements Playable, Pet {
    // Kediye özel bir renk özelliği tanımlanıyor.
    private String color;

    // Cat sınıfının yapıcı metodu (constructor).
    // Parametreler:
    // - name: Kedinin adı.
    // - age: Kedinin yaşı.
    // - weight: Kedinin ağırlığı.
    // - height: Kedinin yüksekliği.
    public Cat(String name, int age, double weight, double height) {
        // Üst sınıf (Animal) yapıcısını çağırarak özellikleri başlatıyoruz.
        super(name, age, weight, height);
    }

    // Kedinin ses çıkarmasını simüle eden metot.
    @Override
    public void makeSound() {
        // Kedinin sesi "Meow!" olarak ekrana yazdırılıyor.
        System.out.println("Meow!");
    }

    // Kedinin miyavlamasını simüle eden özel bir metot.
    public void meow() {
        // Kedinin adıyla birlikte miyavlama sesi ekrana yazdırılıyor.
        System.out.println(name + " is meowing: Meow!");
    }

    // Kedinin oynama davranışını tanımlayan metot.
    @Override
    public void play() {
        // Kedinin oyun oynadığı mesajı ekrana yazdırılıyor.
        System.out.println(name + " is playing with a ball of yarn!");
    }

    // Kedinin beslenme davranışını tanımlayan metot.
    @Override
    public void feed() {
        // Kedinin kedi maması ile beslendiği mesajı ekrana yazdırılıyor.
        System.out.println(name + " is being fed cat food.");
    }

    // Kedinin bakımı (tımar edilmesi) ile ilgili davranışı tanımlayan metot.
    @Override
    public void groom() {
        // Kedinin tımar edildiği mesajı ekrana yazdırılıyor.
        System.out.println(name + " is being groomed.");
    }

    // Kedinin detaylı bilgilerini döndüren metot.
    @Override
    public String getInfo() {
        // Kedin adı, yaşı ve rengi bilgileri döndürülüyor.
        return "Cat [Name: " + name + ", Age: " + age + ", Color: " + color + "]";
    }

    // Kedinin yemek yemesini simüle eden metot.
    @Override
    public void eat() throws FoodNotAvailableException {
        // Yemek bulunamadığı durumlarda bir istisna (exception) atıyoruz.
        throw new FoodNotAvailableException(name + " the cat couldn't find its favorite fish!");
    }
}