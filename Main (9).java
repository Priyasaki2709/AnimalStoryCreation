abstract class Animal {

    // Encapsulation
    private String animalName;
    private String action;
    private String foodName;
    private String identity;
    private String stayPlace;
    private int age;
    private int lifeSpan;
    private int familyCount;

    // Constructor
    public Animal(String animalName,
                  String action,
                  String foodName,
                  String identity,
                  String stayPlace,
                  int age,
                  int lifeSpan,
                  int familyCount) {

        this.animalName = animalName;
        this.action = action;
        this.foodName = foodName;
        this.identity = identity;
        this.stayPlace = stayPlace;
        this.age = age;
        this.lifeSpan = lifeSpan;
        this.familyCount = familyCount;
    }

    // Story Method
    public void tellStory() {

        System.out.println("\n========================================");
        System.out.println("        STORY OF " + animalName.toUpperCase());
        System.out.println("========================================\n");

        System.out.println("A long time ago, deep inside the beautiful "
                + stayPlace + ", there lived a wonderful animal called "
                + animalName + ".");

        System.out.println(animalName
                + " was known as a "
                + identity
                + " and had already lived for "
                + age + " years.");

        System.out.println("Every single morning, "
                + animalName
                + " would happily wake up and start "
                + action
                + " around its home.");

        System.out.println("Whenever "
                + animalName
                + " felt hungry, it enjoyed eating "
                + foodName
                + ", which was its most favorite food.");

        System.out.println(animalName
                + " was never lonely because it lived happily with "
                + familyCount
                + " loving family members.");

        System.out.println("People who visited "
                + stayPlace
                + " always admired "
                + animalName
                + " because animals of this species can live up to "
                + lifeSpan
                + " years.");

        System.out.println("Even after many adventures, "
                + animalName
                + " continued living peacefully and happily in "
                + stayPlace + ".");
    }

    // Abstract Method
    abstract void sound();
}

// Panda Class
class Panda extends Animal {

    public Panda() {
        super("Panda",
                "climbing trees",
                "Bamboo",
                "Gentle Mammal",
                "China Forest",
                8,
                20,
                2);
    }

    @Override
    void sound() {
        System.out.println("Suddenly, Panda happily said: Grrrrr!");
    }
}

// Bison Class
class Bison extends Animal {

    public Bison() {
        super("Bison",
                "running across grasslands",
                "Grass",
                "Wild Mammal",
                "North American Plains",
                10,
                25,
                15);
    }

    @Override
    void sound() {
        System.out.println("Suddenly, Bison proudly shouted: Snort!");
    }
}

// Octopus Class
class Octopus extends Animal {

    public Octopus() {
        super("Octopus",
                "swimming through ocean waves",
                "Crabs",
                "Sea Creature",
                "Ocean",
                4,
                5,
                8);
    }

    @Override
    void sound() {
        System.out.println("Suddenly, Octopus made soft bubbling sounds!");
    }
}

// Anaconda Class
class Anaconda extends Animal {

    public Anaconda() {
        super("Anaconda",
                "slowly crawling through forests",
                "Small Animals",
                "Large Snake",
                "Rainforest",
                12,
                30,
                6);
    }

    @Override
    void sound() {
        System.out.println("Suddenly, Anaconda whispered: Hissssss!");
    }
}

// Rhinoceros Class
class Rhinoceros extends Animal {

    public Rhinoceros() {
        super("Rhinoceros",
                "walking strongly across land",
                "Plants",
                "Strong Mammal",
                "Grassland",
                15,
                40,
                5);
    }

    @Override
    void sound() {
        System.out.println("Suddenly, Rhinoceros loudly said: Grunt!");
    }
}

// Main Class
public class Main {

    public static void main(String[] args) {

        System.out.println("WELCOME TO THE AMAZING ANIMAL STORY WORLD");
        System.out.println("*****************************************\n");

        // Polymorphism + Array of Objects
        Animal animals[] = {
                new Panda(),
                new Bison(),
                new Octopus(),
                new Anaconda(),
                new Rhinoceros()
        };

        // Loop
        for (Animal a : animals) {

            a.tellStory();
            a.sound();


        }

        System.out.println("THE END OF THE ANIMAL STORY WORLD!");
    }
}