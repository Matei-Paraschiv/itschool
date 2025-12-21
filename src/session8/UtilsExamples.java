package session8;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class UtilsExamples {
    public static void main(String[] args) {

        localDateExamples();
        localDateTimeExamples();
        randomExample();

    }

    public static void localDateExamples() {
        LocalDate today = LocalDate.now();
        System.out.println("today is: " + today);

        LocalDate tenDays = today.plusDays(10);
        System.out.println("ten days from now: " + tenDays);

    }

    public static void localDateTimeExamples() {
        LocalDateTime today = LocalDateTime.now();
        System.out.println(today);
        System.out.println(today.plusHours(21));


//        String dateTimeString = "2025-12-09 19:57";
//        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH-mm");
//        LocalDateTime parsedDataTime = LocalDateTime.parse(dateTimeString, formatter);
//        System.out.println(parsedDataTime);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH-mm");
        System.out.println(today.format(formatter));

        LocalDateTime future = LocalDateTime.of(2025, 12, 9, 20, 05);
        String result = future.isBefore(today) ? "before" : "after";
        System.out.println("before or after?: " + result);

        java.util.Date utilDate = new java.util.Date();
        java.sql.Date sqlDate = new java.sql.Date(utilDate.getTime());

        System.out.println("util date: "+utilDate);
        System.out.println("sql date: "+sqlDate);

    }

    public static void randomExample(){
        Random random = new Random();
        int number = random.nextInt(100)+1;
        System.out.println(number);

        double randomDouble = random.nextDouble();
        System.out.println(randomDouble);

        String[] name = {"Marcela", "Marius", "Ionel"};
        System.out.println(name[random.nextInt(name.length)]);

        System.out.println(random.nextBoolean());
    }

    public static void mathExample(){
        int nr1 = 11;
        int nr2 = 32;

        System.out.println(Math.min(nr1, nr2));
        System.out.println(Math.max(nr1, nr2));
        System.out.println(Math.PI);
    }



}
