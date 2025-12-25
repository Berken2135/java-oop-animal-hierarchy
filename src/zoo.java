class Zoo {
    // Hayvanat bahçesinde bir hayvanı ziyaret eden metot.
    // Parametre:
    // - animal: Ziyaret edilen hayvan (Animal sınıfından türetilmiş bir nesne).
    public void visitAnimal(Animal animal) {
        // "At the zoo:" mesajını yazdırır ve ardından hayvanın sesini çıkarır.
        System.out.print("At the zoo: ");
        animal.makeSound(); // Hayvanın makeSound metodu çağrılır.
    }

    // Hayvan üzerinde bir eylem gerçekleştiren metot.
    // Parametre:
    // - animal: Üzerinde işlem yapılacak hayvan (Animal sınıfından türetilmiş bir nesne).
    public void doAction(Animal animal) {
        // Eğer hayvan bir köpekse, bark (havlama) metodu çağrılır.
        if (animal instanceof Dog) {
            ((Dog) animal).bark(); // Dog sınıfına özel havlama davranışı.
        }
        // Eğer hayvan bir kediyse, meow (miyavlama) metodu çağrılır.
        else if (animal instanceof Cat) {
            ((Cat) animal).meow(); // Cat sınıfına özel miyavlama davranışı.
        }
        // Eğer hayvan bir kuşsa, fly (uçma) metodu çağrılır.
        else if (animal instanceof Bird) {
            ((Bird) animal).fly(); // Bird sınıfına özel uçma davranışı.
        }
        // Eğer tanınmayan bir hayvan türü varsa, bir hata mesajı yazdırılır.
        else {
            System.out.println("Unknown animal action!");
        }
    }
}
