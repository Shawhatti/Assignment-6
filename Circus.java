/*
 * Class: CMSC203 
 * Instructor:Grigoriy Grinberg
 * Due: 08/03/26
 * Platform/compiler:Eclipse
 * I pledge that I have completed the programming  
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Adam Shawhatti
*/

import java.util.ArrayList;
import java.util.List;


public class Circus {

    private List<Animal> animals;
    private List<Person> persons;
    private List<Building> buildings;


    public Circus() {

        animals = new ArrayList<>();
        persons = new ArrayList<>();
        buildings = new ArrayList<>();
    }



    // ================= ADD =================

    public void addAnimal(Animal animal) {

        animals.add(animal);
    }


    public void addPerson(Person person) {

        persons.add(person);
    }


    public void addBuilding(Building building) {

        buildings.add(building);
    }



    // ================= GETTERS =================

    public List<Animal> getAnimals() {

        return animals;
    }


    public List<Person> getPersons() {

        return persons;
    }


    public List<Building> getBuildings() {

        return buildings;
    }



    // ================= DISPLAY =================

    public void displayAllAnimals() {

        System.out.println("All Animals:");
        System.out.println("----------------");

        for(Animal animal : animals) {

            System.out.println(animal);
        }
    }



    public void displayAllPersons() {

        System.out.println("All Persons:");
        System.out.println("----------------");

        for(Person person : persons) {

            System.out.println(person);
        }
    }



    public void displayAllBuildings() {

        System.out.println("All Buildings:");
        System.out.println("----------------");

        for(Building building : buildings) {

            System.out.println(building);
        }
    }




    // ================= SORT BY AGE =================

    public void sortAnimalsByAge() {

        for(int i = 0; i < animals.size()-1; i++) {

            int smallest = i;


            for(int j = i+1; j < animals.size(); j++) {

                if(animals.get(j).getAge() < animals.get(smallest).getAge()) {

                    smallest = j;
                }
            }


            Animal temp = animals.get(i);

            animals.set(i, animals.get(smallest));

            animals.set(smallest,temp);
        }
    }




    // ================= SORT BY NAME =================

    public void sortAnimalsByName() {


        for(int i = 0; i < animals.size()-1; i++) {


            int smallest = i;


            for(int j=i+1;j<animals.size();j++) {


                if(animals.get(j).getName()
                        .compareToIgnoreCase(
                        animals.get(smallest).getName()) < 0) {


                    smallest=j;
                }
            }


            Animal temp=animals.get(i);

            animals.set(i, animals.get(smallest));

            animals.set(smallest,temp);
        }
    }





    // ================= SEARCH =================

    public Animal searchAnimal(String name) {


        for(Animal animal : animals) {


            if(animal.getName()
                    .equalsIgnoreCase(name)) {


                return animal;
            }
        }


        return null;
    }

}