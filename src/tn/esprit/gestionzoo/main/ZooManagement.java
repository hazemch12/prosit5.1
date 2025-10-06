package tn.esprit.gestionzoo.main;

import tn.esprit.gestionzoo.entities.*;

public class ZooManagement {

    public static void main(String[] args) {

        // Création du Zoo
        Zoo myZoo = new Zoo("Wildlife Park", "Ariana");

        // Animaux génériques
        Animal lion = new Animal("Cats", "Simba", 8, true);
        Animal dog = new Animal("Canine", "Snoopy", 2, true);

        // Animaux terrestres et aquatiques
        Aquatic fish = new Aquatic("Fish", "Nemo", 1, false, "Sea");
        Terrestrial cat = new Terrestrial("Feline", "Kitty", 4, true, 4);

        // Sous-classes d’Aquatic
        Dolphin flipper = new Dolphin("Cetacean", "Flipper", 10, true, "Ocean", 25.5f);
        Penguin pingu = new Penguin("Bird", "Pingu", 3, false, "Antarctica", 10.0f);

        // Ajout d’animaux au zoo
        myZoo.addAnimal(lion);
        myZoo.addAnimal(dog);
        myZoo.addAnimal(fish);
        myZoo.addAnimal(cat);
        myZoo.addAnimal(flipper);
        myZoo.addAnimal(pingu);

        // Affichage des animaux
        myZoo.displayAnimals();

        // Test de la méthode swim()
        fish.swim();
        flipper.swim();
        pingu.swim();
    }
}
