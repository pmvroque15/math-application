package com.pluralsight;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class MathApp {
    static void main() {

        //Question 1: Create two variables to represent the salary for Bob and Gary, name them
        // declare variables here
        int bobSalary = 45000;
        int garySalary = 50000;
        int highestSalary;
        // then code solution
        highestSalary = Math.max(bobSalary, garySalary);
        // then use System.out.println() to display results
        // ex: System.out.println("The answer is " + answer);
        System.out.println("The highest salary is $" + highestSalary);


        // Question 2: Find and display the smallest of two variables named carPrice and
        // declare variables here
        int carPrice;
        int truckPrice;
        int smallestPrice;
        // then code solution
        carPrice = 70000;
        truckPrice = 100000;

        smallestPrice = Math.min(carPrice, truckPrice);
        // then use System.out.println() to display results
        System.out.println("The smallest price is $" + smallestPrice);


        // Question 3: Find and display the area of a circle whose radius is 7.25
        // declare variables here
        double radius;
        double circleArea;
        // then code solution
        radius = 1.75;

        circleArea = Math.PI * Math.pow(radius, 2);
        // then use System.out.println() to display results
        System.out.println("The area of the circle is: " + circleArea);


        //Question 4: Find and display the square root a variable after it is set to 5.0
        // declare variables here
        double number;
        double squareRoot;
        // then code solution
        number = 25;

        squareRoot = Math.sqrt(25);
        // then use System.out.println() to display results
        System.out.println(squareRoot);


        //Question 5: Find and display the distance between the points (5, 10) and (85, 50)
        // declare variables here
        double x1, x2;
        double y1, y2;
        // then code solution: sqrt of (x2 - x1)^2 + (y2-y1)^2
        x1 = 5;
        x2 = 10;
        y1 = 85;
        y2 = 50;

        double differenceOfX = Math.pow((x2 - x1), 2);
        double differenceOfY = Math.pow((y2 - y1), 2);
        double sumOfTwoPoints = differenceOfX + differenceOfY;
        double squareRootOfTwoPoints = Math.sqrt(sumOfTwoPoints);
        // then use System.out.println() to display results
        System.out.println("The distance of between (" + (int)x1 + "," + (int)x2 + ") and (" + (int)y1 + "," + (int)y2 + ") is " + squareRootOfTwoPoints);


        //Question 6: Find and display the absolute (positive) value of a variable after it is set to -3.8
        // declare variables here
        double givenNumber;
        double absoluteNumber;
        // then code solution
        givenNumber = -3.8;

        absoluteNumber = Math.abs(givenNumber);
        // then use System.out.println() to display results
        System.out.println("The absolute number of " + givenNumber + " is: " + absoluteNumber);


        //Question 7: Find and display a random number between 0 and 1
        // declare variables here
        double randomNumber;
        // then code solution
        randomNumber = Math.random();
        // then use System.out.println() to display results
        System.out.println("Your random number: " + randomNumber);


        // Question 8: Calculate how many minutes are in 24 days, use a variable for each value you calculate with. BONUS: How many milliseconds?
        // declare variables here
        double days;
        double hourInMinutes;
        double hourInMilliseconds;
        double minutesInDays;
        double daysInMilliseconds;
        // then code solution
        days = 24;
        hourInMinutes = 1440;
        hourInMilliseconds = 86400000;

        minutesInDays  = days * hourInMinutes;
        daysInMilliseconds = days * hourInMilliseconds;
        // then use System.out.println() to display results
        System.out.println("Minutes in " + (int)days + " days is: " + minutesInDays);
        System.out.println("Milliseconds in " + (int)days + " days is: " + daysInMilliseconds);
        // declare variables here

        }
    }