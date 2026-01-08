public class Interfacess {
    public static void main(String[] args) {
        Bear b = new Bear();
        b.eatMeet();
        b.eatVeg();
    }
}

interface Carnivore {
    void eatMeet();
}

interface Herbivore {
    void eatVeg();
}

class Bear implements Carnivore, Herbivore {
    public void eatMeet(){
        System.out.println("Can eat meet");
    }

    public void eatVeg() {
        System.out.println("can eat veg");
    }

}