package tn.esprit.gestionzoo.entities;

public class Aquatic extends Animal {  // extends = héritage
    protected String habitat; // environnement (ex: mer, océan, bassin)

    // Constructeur par défaut
    public Aquatic() {}

    // Constructeur paramétré
    public Aquatic(String family, String name, int age, boolean isMammal, String habitat) {
        super(family, name, age, isMammal); // Appelle le constructeur de Animal
        this.habitat = habitat;
    }

    @Override
    public String toString() {
        return super.toString() + ", habitat='" + habitat + '\'';
    }

    public void swim() {
        System.out.println("This aquatic animal is swimming.");
    }
}
