package ec.edu.espoch.animal_kingdom;

public class Animal_kingdom {

    public static void main(String[] args) {
        Animals dogs = new Dogs();
        Animals wolves = new Wolves();
        Animals liones = new Liones();
        Animals cats = new Cats();
        Animals[] animals = new Animals[4];
        animals[0] = dogs;
        animals[1] = wolves;
        animals[2] = liones;
        animals[3] = cats;
        for (int i = 0; i < animals.length; i++) {
            System.out.println("Name Scientific: " + animals[i].getScientificName());
            System.out.println("------------------");
            System.out.println("Sound:" + animals[i].getSound());
            System.out.println("------------------");
            System.out.println("Food: " + animals[i].getFood());
            System.out.println("------------------");
            System.out.println("Habitat" + animals[i].getHabiat());
            System.out.println("------------------");
        }

    }
}
