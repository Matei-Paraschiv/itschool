package session7;

//Am ales Beginner Level si Medium Level pentru aceasta tema
public class HW {
    public static void main(String[] args) {

        //exercitiul 1
        String text1 = "Exercitiul Unu";
        StringBuilder sb1 = new StringBuilder(text1);

        System.out.println("Exercitiul 1:");
        System.out.println("textul inversat este: " + sb1.reverse());
        System.out.println();

        //exercitiul 2
        String text2 = "Exercitiul luiticrexE";
        StringBuilder sb2 = new StringBuilder(text2);

        sb2.reverse();

        System.out.println("Exercitiul 2:");

        if (text2.equals(sb2.toString()))
            System.out.println("Avem palindrom");
        else System.out.println("Nu avem palindrom :(");

        System.out.println();


        //exercitiul 3
        System.out.println("Exercitiul 3:");

        String text3 = "Ana";
        StringBuilder sb3 = new StringBuilder(text3);

        //varianta 1:
        //sb3.append(" are mere");

        //varianta 2:
//        sb3.append(" are").append(" mere");

        //varianta 3, ca in exemplele de la curs:
        String[] cuvinte = {"are", "mere"};

        sb3.append(" ");
        for (String cuvant : cuvinte) {
            sb3.append(cuvant);
            sb3.append(" ");
        }

        System.out.println(sb3);
        System.out.println();


        //exericitul 4:
        System.out.println("Exercitiul 4:");

        String text4 = "Ma me mi mo mu";
        StringBuilder sb4 = new StringBuilder();
        String[] vocale = {"a", "e", "i", "o", "u"};

        for (int i = 0; i < text4.length(); i++) {
            char literaCurenta = text4.charAt(i);
            int ok = 1; // n avem vocala

            for (String vocala : vocale)
                if (vocala.equals(String.valueOf(literaCurenta))) {
                    ok = 0; //avem vocala
                    break;
                }

            if (ok == 1)
                sb4.append(literaCurenta);
        }

        System.out.println(sb4);
        System.out.println();


        //exercitiul 5:
        System.out.println("Exercitiul 5:");
        String text5 = "nu imi plac literele mari";
        StringBuilder sb5 = new StringBuilder(text5);

        sb5.setCharAt(0, Character.toUpperCase(sb5.charAt(0)));

        for (int i = 1; i < text5.length(); i++) {
            char spatiu = text5.charAt(i - 1);
            char literaCurenta = text5.charAt(i);

            if (spatiu == ' ')
                sb5.setCharAt(i, Character.toUpperCase(sb5.charAt(i)));
        }

        System.out.println(sb5);
        System.out.println();


        //Nivel Medium
        //exercitiul 1:
        System.out.println("Exercitiul 1M:");

        String str1 = "Ma duc la facultate";
        StringBuilder sbu1 = new StringBuilder(str1);
        String replacementWord = "sala";
        String replacedWord = "facultate";

        int index = sbu1.indexOf(replacedWord);

        while (index >= 0) {
            int sfarsitCuvantVechi = index + replacedWord.length();

            sbu1.replace(index, sfarsitCuvantVechi, replacementWord);

            index = sbu1.indexOf(replacedWord, index + replacementWord.length());
        }

        System.out.println(sbu1);
        System.out.println();


        //exercitiul 2:
        System.out.println("Exercitiul 2M:");

        String str2 = "ana are mere";
        StringBuilder sbu2 = new StringBuilder();

        for (int i = 0; i < str2.length(); i++) {
            char literaCurenta = str2.charAt(i);
            //aparent daca o litera nu a aparut, valoare indexului ei e -1
            if (sbu2.indexOf(String.valueOf(literaCurenta)) == -1 || literaCurenta == ' ')
                sbu2.append(literaCurenta);
        }

        System.out.println(sbu2.toString());
        System.out.println();


        //exercitiul 3:
        System.out.println("Exercitiul 3M:");

        String str3 = "Ana si pere";
        StringBuilder sbu3 = new StringBuilder(str3);
        String completari = "are mere ";

        int indexUndeInseram = str3.indexOf("si");

        sbu3.insert(indexUndeInseram, completari);

        System.out.println(sbu3);
        System.out.println();





    }
}
