package session7;

public class StringExamples {
    public static void main(String[] args) {
        //stringPool();
        //stringOperators();
        //stringMethods();
        stringBuilder();
    }

    public static void stringPool() {
        String str1 = "Hello world";
        String str2 = "Hello world";
        String str3 = new String("Hello world");
        String str4 = new String("Hello world");

        System.out.println("str1 == str2?: " + (str1 == str2));
        System.out.println("str1 location: " + System.identityHashCode(str1));
        System.out.println("str2 location: " + System.identityHashCode(str2));

        System.out.println("str3 == str4?: " + (str3 == str4));
        System.out.println("str3 location: " + System.identityHashCode(str3));
        System.out.println("str4 location: " + System.identityHashCode(str4));
        System.out.println("str3 equals str4?: " + str3.equals(str4));

        str2 = "hello world";
        System.out.println("str1 == str2?: " + (str1 == str2));


    }

    public static void stringOperators() {
        String code1 = "PROD123";
        String code2 = new String("PROD123");
        String code3 = "PROD123";
        String code4 = "PROD";

        code4 = code4 + 123; // code4 += 123;
        System.out.println("valoarea lui code4: " + code4);
        System.out.println("code1 == code4?: " + (code1 == code4));
        System.out.println("comparam code1 cu code3: " + (code1 == code3));
        System.out.println("comparam code1 cu code2: " + (code1 == code2));

    }

    public static void stringMethods(){

        String str1 = "Hello World";
        int pozitieMijloc = str1.length()/2;
        String substring1 = str1.substring((pozitieMijloc - 1), (pozitieMijloc + 2));
        System.out.println("subtstring : "  +substring1);

        String str2 = "Mar cel";
        System.out.println("split str2: " + str2.split(" ")[0]);
        System.out.println("split str2: " + str2.split(" ")[1]);

    }

    public static void stringBuilder(){
        StringBuilder sb = new StringBuilder("Hello World");
        System.out.println(sb);
        System.out.println("locatia lui sb: " + System.identityHashCode(sb));
        sb.append(", java");
        System.out.println(sb);
        System.out.println("locatia lui sb: " + System.identityHashCode(sb));

        sb.insert(6, "and");
        System.out.println(sb);

        //de ce e util SB
        String[] names = {"Marcel", "Ioana", "Marius"};
        StringBuilder sbNames = new StringBuilder();
        for (String name: names){
            sbNames.append(name).append(", ");
        }
        System.out.println(sbNames);


    }

}
