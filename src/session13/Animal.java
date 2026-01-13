package session13;

public abstract class Animal {

    public void eat(){
        System.out.println("This animal can eat");
    }

    public abstract void makeSound();

}

//interfata
interface Pet{
    void poop();
}

class Cat extends Animal implements Pet{

    @Override
    public void makeSound(){
        System.out.println("The cat meows");
    }

    @Override
    public void poop(){
        System.out.println("Cat makes magic");
    }

//    //non-contract
//    @Override
//    public void eat(){
//        System.out.println("My cat eats like a lion");
//    }

}