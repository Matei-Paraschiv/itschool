package session11;

public class TipuriMostenire {

}

//mostenire simpla
class A{}

class B extends A{}


//mostenire multilevel
class Building{}

class Apartament extends Building{}

class Room extends Apartament{}


//mostenire ierarhica (ca la arbori)
class Supercar{}

class Ferrari extends Supercar{}

class Lamborghini extends Supercar{}


//problema mostenirii diamant
//class Shape{}
//
//class Square extends Shape{
//    public void latura(){
//        System.out.println("latura patrat");
//    }
//}
//class Dreptunghi extends Shape{
//    public void latura(){
//        System.out.println("latura dreptunghi");
//    }
//}
//
//class Paralelipiped extends Square, Dreptunghi{}
//
//public static void main(String[] args) {
//    Paralelipiped p1 = new Paralelipiped();
//    p1.latura();
//}

