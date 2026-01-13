package session12;

public class Fruit {

    public String taste() {
        return "fruit has taste";
    }

    public String colour() {
        return "Fruit has colour";
    }
}

class Apple extends Fruit {
    //dam override la metode ca sa adaptam pentru mar
    @Override
    public String taste(){
        return "Apple tastes good";
    }

    @Override
    public String colour(){
        return "Apple is red";
    }
}

class Orange extends Fruit{

    @Override
    public String taste() {
        return "Orange tastes better";
    }

    @Override
    public String colour() {
        return "Orange has colour orange";
    }
}


class FruitTest{
    public static void main(String[] args) {
        Apple apple = new Apple();
        System.out.println(apple.taste());
        System.out.println(apple.colour());

        Fruit fruit = new Fruit();
        System.out.println(fruit.taste());
        System.out.println(fruit.colour());

        Fruit fruit1 = new Apple();
        System.out.println(fruit1.taste());
        System.out.println(fruit1.colour());
        System.out.println(apple.taste());
        System.out.println(apple.colour());

//        //java.lang.ClassCastException
//        Fruit fruit2 = new Fruit();
//        Orange orange = (Orange)fruit2;
//        System.out.println(orange.taste());
//        System.out.println(orange.colour());



    }
}
