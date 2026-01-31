package main;
import java.util.ArrayList;
public class Zoo {
    private String zooName;
     public Zoo(String zooName) {
        this.zooName = zooName;
    }
    public String getZooName() {
        return zooName;
    }
    private ArrayList<Animal> animals=new ArrayList<>();
    public void addAnimal(Animal animal){
        animals.add(animal);
    }
    public void listAnimals(){
        System.out.println(zooName+" contains the following animals:");
        for (Animal animal : animals) {
    System.out.println(
        animal.getSpecies() + ": " +
        animal.getName() + ", " +
        animal.getAge() + " years"
    );
}
    }
    public void animalsRun(int laps){
        for(Animal animal:animals){
            for(int i=1;i<=laps;i++){
                System.out.println(animal.getName()+" runs really fast!");
            }
        }
    }

}
