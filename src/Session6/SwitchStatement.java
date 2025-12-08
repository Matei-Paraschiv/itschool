package Session6;

import java.util.Scanner;

public class SwitchStatement {

    public static final int MONDAY = 1;
    public static final int TUESDAY = 2;
    public static final int WEDNESDAY = 3;
    public static final int THURSDAY = 4;
    public static final int FRIDAY = 5;


    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int valoare = input.nextInt();


        //printDayOfWeek();

    //    printDayOfWeekSimpleEdition();

        //printGrade();

        printDayOfWeekSimpleEdition(valoare);


    }

    private static void printDayOfWeekSimpleEdition(int day) {
//        Scanner input = new Scanner(System.in);
//        System.out.println("Inserati 1-5 numarul zilei: ");
//        int day = input.nextInt();

        switch (day) {
            case MONDAY -> System.out.println("Monday");
            case TUESDAY -> System.out.println("Tuesday");
            case WEDNESDAY -> System.out.println("Wednesday");
            case THURSDAY -> System.out.println("Thursday");
            case FRIDAY -> System.out.println("Friday");
            default -> System.out.println("probabil weekend");
        }
    }



    private static void printDayOfWeek() {
        Scanner input = new Scanner(System.in);
        System.out.println("Introdu ziua: ");
        String day = input.nextLine();

        switch (day) {
            case "Monday":
                System.out.println("today is Monday");
                break;
            case "Tuesday":
                System.out.println("today is Tuesday");
                break;
            case "Wednesday":
                System.out.println("today is Wednesday");
                break;
            default:
                System.out.println("E weekend");
        }
    }

    //sintaxa mai friendly


    private static void printGrade(){
        Scanner input = new Scanner(System.in);
        System.out.println("Inserati o nota de la A la D: ");

        char grade = input.nextLine().toUpperCase().charAt(0);

        switch(grade){
            case 'A' -> System.out.println("great");
            case 'B' -> System.out.println("almost");
            case 'C' -> System.out.println("decent");
            case 'D' -> System.out.println("tragic");
        }

    }

}


