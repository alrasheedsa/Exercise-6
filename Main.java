package org.example;
import java.util.Scanner;
public class Main {
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {

        //-------------------------------------------------------------------------------------------------------------------
        // Q1 take 2 numbers from user tehn apply arithmetic operation (+, -, *, /, %)
        // if second number = 0 throw exception because division by zero
        calculate2Number();

        //-------------------------------------------------------------------------------------------------------------------
        // Q2 take number form user then inside 'for loop' multiply number by i from 1 to 10
        multiple();

        //-------------------------------------------------------------------------------------------------------------------
        // Q3 take radius from user then calculate area
        // throw exception if radius is negative
        try {
            calculateC();
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }


        //-------------------------------------------------------------------------------------------------------------------
        // Q4 take count of numbers from user then inside 'for loop' read numbers and sum them divide sum by count
        // throw exception if count <= 0
        try {
            calculateAverage();
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }


        //-------------------------------------------------------------------------------------------------------------------
        // Q5 take 3 numbers from user then compare if sum   first and second equal third number
        compareSum();


        //-------------------------------------------------------------------------------------------------------------------
        // Q6 take string from user then  inside 'for loop' start from last character and add each char into reversed
        // throw exception if string is empty
        try {
            reverse();
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        //-------------------------------------------------------------------------------------------------------------------
        // Q7 take number from user then check if number % 2 == 0
        checkOdd();

        //-------------------------------------------------------------------------------------------------------------------
        // Q8 take temperaturefrom user then convert it to Fahrenheit
        convertCelsius();

        //-------------------------------------------------------------------------------------------------------------------
        // Q9 take string and index from user then check if index  valid
        // if valid print character at that index else print invalid index
        CharacterIndex();

        //-------------------------------------------------------------------------------------------------------------------
        // Q10 take width and height from user then calculate
        calculate();

        //-------------------------------------------------------------------------------------------------------------------
        // Q11 take 2 numbers from user then compare them using  operators ==, !=, <, >, <=, >=
        compare();

        //-------------------------------------------------------------------------------------------------------------------
        // Q12 take total second from user then convert to hours, minutes, and seconds
        convertSecond();

        //-------------------------------------------------------------------------------------------------------------------
        // Q13 take 4 numbers from user then compare if all numbers are equal
        check4Numbers();

        //-------------------------------------------------------------------------------------------------------------------
        // Q14 take number from user then check if number is positive, negative, or zero
        checkNumber();

        //-------------------------------------------------------------------------------------------------------------------
        // Q15 take numbers from user until user enter -1
        // count how many positive, negative, and zero
        countNumbers();

        //-------------------------------------------------------------------------------------------------------------------
        // Q16 take number from user and set reversed = 0
        // then inside 'while loop' take last digit  to reverse
        reverseNumber();

        //-------------------------------------------------------------------------------------------------------------------
        // Q17 take numbers from user until enterr0
        // then identify largest and smallest
        LargestSmallest();

        //-------------------------------------------------------------------------------------------------------------------
        // Q18 take string from user then find  repeated char
        // update max character when count is greater than max
        findFrequent();
    }


    static void calculate2Number() {
        try {
            System.out.print("Enter first number: ");
            double first = scanner.nextDouble();
            System.out.print("Enter second number: ");
            double second = scanner.nextDouble();

            if (second == 0) {
                throw new ArithmeticException("Cant divide by zero");
            }
            System.out.println(first + second);
            System.out.println(first - second);
            System.out.println(first * second);
            System.out.println(first / second);
            System.out.println(first % second);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            scanner.nextLine();
        }
    }
    static void multiple() {
        try {
            System.out.print("Enter number: ");
            int number = scanner.nextInt();

            for (int i = 1; i <= 10; i++) {
                System.out.println(number + " * " + i + " = " + (number * i));
            }
        } catch (Exception e) {
            System.out.println("Invalid input");
            scanner.nextLine();
        }
    }
    static void calculateC() throws IllegalArgumentException {
        System.out.print("Enter radius: ");
        double radius = scanner.nextDouble();

        if (radius < 0) {
            throw new IllegalArgumentException(" cant be negative");
        }
        System.out.println("Area: " + (Math.PI * radius * radius));
        System.out.println("Perimeter: " + (2 * Math.PI * radius));
    }
    static void calculateAverage() throws IllegalArgumentException {
        int sum = 0;
        System.out.print("Enter count of numbers: ");
        int count = scanner.nextInt();

        if (count <= 0) {
            throw new IllegalArgumentException("Count must greater  zero");
        }
        for (int i = 0; i < count; i++) {
            sum += scanner.nextInt();
        }
        System.out.println("Average: " + (sum / (double) count));
    }
    static void compareSum() {
        try {
            int first = scanner.nextInt();
            int second = scanner.nextInt();
            int third = scanner.nextInt();

            if (first + second == third)
                System.out.println("Equal");
            else System.out.println("Not Equal");
        } catch (Exception e) {
            System.out.println("Invalid input");
            scanner.nextLine();
        }
    }
    static void reverse() throws IllegalArgumentException {
        scanner.nextLine();
        String text = scanner.nextLine();

        if (text.isEmpty()) {
            throw new IllegalArgumentException("String cannt be empty");
        }
        String reversed = "";
        for (int i = text.length() - 1; i >= 0; i--) {
            reversed += text.charAt(i);
        }
        System.out.println(reversed);
    }
    static void checkOdd() {
        int number = scanner.nextInt();

        if (number % 2 == 0)
            System.out.println("Even");
        else
            System.out.println("Odd");
    }
    static void convertCelsius() {
        try {
            double celsius = scanner.nextDouble();
            System.out.println((celsius * 1.8) + 32);
        } catch (Exception e) {
            System.out.println("Invalid input");
            scanner.nextLine();
        }
    }
    static void CharacterIndex() {
        scanner.nextLine();
        String text = scanner.nextLine();
        int index = scanner.nextInt();

        if (index >= 0 && index < text.length())
            System.out.println(text.charAt(index)); else System.out.println("Invalid index");
    }
    static void calculate() {
        try {
            double width = scanner.nextDouble();
            double height = scanner.nextDouble();

            System.out.println("Area: " + (width * height));
            System.out.println("Perimeter: " + (2 * (width + height)));
        } catch (Exception e) {
            System.out.println("Invalid input");
            scanner.nextLine();
        }
    }
    static void compare() {
        int first = scanner.nextInt();
        int second = scanner.nextInt();

        if (first == second) System.out.println("==");
        if (first != second) System.out.println("!=");
        if (first < second) System.out.println("<");
        if (first > second) System.out.println(">");
        if (first <= second) System.out.println("<=");
        if (first >= second) System.out.println(">=");
    }
    static void convertSecond() {
        try {
            int totalSeconds = scanner.nextInt();

            int hours = totalSeconds / 3600;
            int minutes = (totalSeconds % 3600) / 60;
            int seconds = totalSeconds % 60;

            System.out.println(hours + ":" + minutes + ":" + seconds);
        } catch (Exception e) {
            System.out.println("Invalid input");
        }
    }
    static void check4Numbers() {
        int a = scanner.nextInt();
        int b = scanner.nextInt();

        int c = scanner.nextInt();

        int d = scanner.nextInt();

        if (a == b && b == c && c == d){

            System.out.println("Equal");
        }

        else System.out.println("Not Equal");
    }
    static void checkNumber() {
        int number = scanner.nextInt();
        if (number > 0)
            System.out.println("Positive");
        else if (number < 0)
            System.out.println("Negative");
        else
            System.out.println("Zero");
    }
    static void countNumbers() {
        try {
            int positive = 0, negative = 0, zero = 0;

            while (true) {
                int number = scanner.nextInt();

                if (number == -1) break;
                if (number > 0) positive++;
                else if (number < 0) negative++;
                else zero++;
            }
            System.out.println("Positive: " + positive);
            System.out.println("Negative: " + negative);
            System.out.println("Zero: " + zero);
        } catch (Exception e) {
            System.out.println("Invalid input");
        }
    }
    static void reverseNumber() {
        try {
            int number = scanner.nextInt();
            int reversed = 0;
            while (number != 0) {
                reversed = reversed * 10 + (number % 10);
                number /= 10;
            }
            System.out.println(reversed);
        } catch (Exception e) {
            System.out.println("Invalid input");
        }
    }
    static void LargestSmallest() {
        try {
            int first = scanner.nextInt();
            if (first == 0) return;
            int max = first;
            int min = first;

            while (true) {
                int number = scanner.nextInt();
                if (number == 0) break;
                if (number > max) max = number;
                if (number < min) min = number;
            }
            System.out.println("Largest: " + max);
            System.out.println("Smallest: " + min);
        } catch (Exception e) {
            System.out.println("Invalid input");
        }
    }
    static void findFrequent() {
        scanner.nextLine();
        String text = scanner.nextLine();

        char maxChar = ' ';
        int maxCount = 0;

        for (int i = 0; i < text.length(); i++) {
            char currentChar = text.charAt(i);
            if (currentChar == ' ') continue;
            int count = 0;
            for (int j = 0; j < text.length(); j++) {
                if (text.charAt(j) == currentChar) {
                    count++;
                }
            }
            if (count > maxCount) {
                maxCount = count;
                maxChar = currentChar;
            }
        }
        System.out.println(maxChar + " : " + maxCount);
    }
}