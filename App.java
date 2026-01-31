package main;
import java.util.Scanner;
public class App 
{
     public static void main( String[] args )
   {

     Scanner scanner=new Scanner(System.in);
     System.out.println("Please, name the zoo:");
    String zooname = scanner.nextLine();

Zoo zoo = new Zoo(zooname);
        while (true){   
            System.out.println("1) Create a new animal, 2) List all animals, 3) Run animals, 0) End the program");
            int strchoice=scanner.nextInt();
            if (scanner.hasNextLine()) scanner.nextLine();
            if(strchoice<0||strchoice>3 ){
                System.out.println("Wrong input value");
                continue;
            } else if (strchoice==0){
                System.out.println("Thank you for using the program.");
                break;
            } else if (strchoice==1){
                try {

                System.out.println("What species?");
                String species=scanner.nextLine();
                System.out.println("Enter the name of the animal:");
                String aniname=scanner.nextLine();
                System.out.println("Enter the age of the animal:");
                int age=scanner.nextInt();
                if (scanner.hasNextLine()) scanner.nextLine();
                Animal animal = new Animal(species, aniname, age);
                zoo.addAnimal(animal);
                } catch(Exception e) {
    System.out.println("Wrong input value");
    scanner.nextLine();
    continue;
            }

            


        } else if (strchoice==2){
            zoo.listAnimals();
        } else if (strchoice==3){
            System.out.println("How many laps?");
            int laps=scanner.nextInt();
            scanner.nextLine();
            zoo.animalsRun(laps);
        }
    }
}}
