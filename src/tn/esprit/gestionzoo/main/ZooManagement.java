package tn.esprit.gestionzoo.main;

import tn.esprit.gestionzoo.entities.*;

public class ZooManagement {

    public static void main(String[] args) {

        Zoo myZoo = new Zoo("Wildlife Park", "Ariana");

        Dolphin d1 = new Dolphin("Delphinidae", "Flipper", 5, true, "Ocean", 25.6f);
        Dolphin d2 = new Dolphin("Delphinidae", "Dolly", 3, true, "Sea", 18.3f);
        Penguin p1 = new Penguin("Spheniscidae", "Pingo", 4, false, "Bassin", 12.5f);
        Penguin p2 = new Penguin("Spheniscidae", "Tux", 6, false, "Antarctica", 20.0f);

        myZoo.addAquaticAnimal(d1);
        myZoo.addAquaticAnimal(d2);
        myZoo.addAquaticAnimal(p1);
        myZoo.addAquaticAnimal(p2);

        myZoo.makeAquaticAnimalsSwim();

        System.out.println("\nMax Penguin Swimming Depth: " + myZoo.maxPenguinSwimmingDepth() + " meters");


        myZoo.displayNumberOfAquaticTypes();
    }
}
