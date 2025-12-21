package session10;

public class Main {

    public static void main(String[] args) {
        Person p1 = new Person("Marcel", 30);
        Person p2 = new Person("Andrei", 21);

        System.out.println("voi printa numele primei persoane: " + p1.getName());
        System.out.println("voi printa numele celei de-a doua persoane:" + p2.getName());

        p1.setName("Petronela");
        System.out.println("acum numele primei persoane este: " + p1.getName());
        p2.setAge(38);
        p2.getDetails();

    }


}
