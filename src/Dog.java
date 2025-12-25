class Dog extends Animal implements Playable, Pet {
    // Köpeğin cinsini (breed) tanımlayan özel bir değişken.
    private String breed;

    // Dog sınıfının yapıcı metodu (constructor).
    // Parametreler:
    // - name: Köpeğin adı.
    // - age: Köpeğin yaşı.
    // - weight: Köpeğin ağırlığı.
    // - height: Köpeğin yüksekliği.
    public Dog(String name, int age, double weight, double height) {
        // Üst sınıf (Animal) yapıcısını çağırarak özellikleri başlatıyoruz.
        super(name, age, weight, height);
    }

    // Köpeğin ses çıkarmasını simüle eden metot.
    @Override
    public void makeSound() {
        // Köpeğin sesi "Woof!" olarak ekrana yazdırılıyor.
        System.out.println("Woof!");
    }

    // Köpeğin havlamasını simüle eden özel bir metot.
    public void bark() {
        // Köpeğin adıyla birlikte havlama sesi ekrana yazdırılıyor.
        System.out.println(name + " is barking: Woof!");
    }

    // Köpeğin oynama davranışını tanımlayan metot.
    @Override
    public void play() {
        // Köpeğin "fetch" oynadığı mesajı ekrana yazdırılıyor.
        System.out.println(name + " is playing fetch!");
    }

    // Köpeğin beslenme davranışını tanımlayan metot.
    @Override
    public void feed() {
        // Köpeğin köpek maması ile beslendiği mesajı ekrana yazdırılıyor.
        System.out.println(name + " is being fed dog food.");
    }

    // Köpeğin tımar edilmesini tanımlayan metot.
    @Override
    public void groom() {
        // Köpeğin tımar edildiği mesajı ekrana yazdırılıyor.
        System.out.println(name + " is being groomed.");
    }

    // Köpeğin detaylı bilgilerini döndüren metot.
    @Override
    public String getInfo() {
        // Köpeğin adı, yaşı ve cinsi bilgileri döndürülüyor.
        return "Dog [Name: " + name + ", Age: " + age + ", Breed: " + breed + "]";
    }

    // Köpeğin yemek yemesini simüle eden metot.
    @Override
    public void eat() {
        try {
            // Üst sınıftaki (Animal) eat() metodunu çağırıyoruz.
            super.eat();
        } catch (FoodNotAvailableException e) {
            // Üst sınıftan gelen istisna (exception) mesajını özel bir köpek mesajı ile gösteriyoruz.
            System.out.println("Dog-specific message: " + e.getMessage());
        }
    }
}