package session12;

public class Animal {

    public void makeSound(){
        System.out.println("animal make sounds");
    }

    public void sleep(){
        System.out.println("animal sleeps");
    }
}

class Dog extends Animal{
    @Override
    public void makeSound(){
        System.out.println("Dog barks");
    }

    @Override
    public void sleep(){
        System.out.println("Dog sleeps");
    }

    public void fetch(){
        System.out.println("Dog get the ball");
    }
}


class Cat extends Animal{
    @Override
    public void makeSound(){
        System.out.println("Cat meows");
    }

    @Override
    public void sleep(){
        System.out.println("Cat sleeps");
    }

    public void scratch(){
        System.out.println("cat scratches itself");
    }
}

class AnimalTest{
    public static void main(String[] args) {
        Animal myAnimal = new Dog();
        myAnimal.makeSound();
        myAnimal.sleep();

        System.out.println(myAnimal.getClass().getSimpleName());

        try{
            Cat cat =(Cat)myAnimal;
            cat.makeSound();
        }catch(ClassCastException exception){
            System.out.println("Eroare la cast dintre un caine si o pisica " + exception);
        }

        Animal animal = new Cat();
        Cat cat = (Cat) animal;
        cat.makeSound();
        cat.sleep();
        cat.scratch();

        System.out.println(cat instanceof Cat);
        System.out.println(animal instanceof Cat);
        System.out.println(myAnimal instanceof Dog);
    }
}

