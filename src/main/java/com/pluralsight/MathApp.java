package com.pluralsight;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class MathApp {
    static void main() {
        // Questions:
//        1. Create two variables to represent the salary for Bob and Gary, name them
//        bobSalary and garySalary. Create a new variable named
//        highestSalary. Determine whose salary is greater using Math.max() and
//        store the answer in highestSalary. Set the initial salary variables to any value
//        you want. Print the answer (i.e "The highest salary is …")
//        2. Find and display the smallest of two variables named carPrice and
//        truckPrice. Set the variables to any value you want.
//        3. Find and display the area of a circle whose radius is 7.25
//        4. Find and display the square root a variable after it is set to 5.0
//        5. Find and display the distance between the points (5, 10) and (85, 50)
//        6. Find and display the absolute (positive) value of a variable after it is set to -3.8
//        7. Find and display a random number between 0 and 1
//        8. Calculate how many minutes are in 24 days, use a variable for each value you
//        calculate with. BONUS: How many milliseconds?

        //Question 1:
        // declare variables here
        int bobSalary = 45000;
        int garySalary = 50000;
        int highestSalary;
        // then code solution
        highestSalary = Math.max(bobSalary, garySalary);
        // then use System.out.println() to display results
        // ex: System.out.println("The answer is " + answer);
        System.out.println("The highest Salary is: " + highestSalary);


        // Question 2:
        // declare variables here
        int carPrice = 70000;
        int truckPrice = 100000;
        int smallestPrice;
        // then code solution
        smallestPrice = Math.min(carPrice, truckPrice);
        // then use System.out.println() to display results
        System.out.println("The smallest price is " + smallestPrice);


        // Question 3:
        // declare variables here
        double radius = 1.75;
        double circleArea;
        // then code solution
        circleArea = Math.PI * Math.pow(radius, 2);
        // then use System.out.println() to display results
        System.out.println("The area of the circle is: " + circleArea);


        //Question 4:
        // declare variables here
        double number = 25;
        double squareRoot;
        // then code solution
        squareRoot = Math.sqrt(25);
        // then use System.out.println() to display results
        System.out.println(squareRoot);


        //Question 5:
        // declare variables here
        double x1 = 5, x2 = 10;
        double y1 = 85, y2= 50;
        // then code solution: sqrt of (x2 - x1)^2 + (y2-y1)^2
        double differenceOfX =  Math.pow((x2 - x1), 2);
        double differenceOfY =  Math.pow((y2 - y1), 2);
        double sumOfTwoPoints = differenceOfX + differenceOfY;
        double squareRootOfTwoPoints = Math.sqrt(sumOfTwoPoints);
        // then use System.out.println() to display results
        System.out.println("The distance of between (" + x1 + "," + x2 + ") and (" + y1 + y2 + ") is " + squareRootOfTwoPoints);

        //Question 6: Find and display the absolute (positive) value of a variable after it is set to -3.8
        // declare variables here
        double givenNumber = -3.8;
        double absoluteNumber;
        // then code solution
        absoluteNumber = Math.abs(givenNumber);
        // then use System.out.println() to display results
        System.out.println("The absolute number of " + givenNumber + " is: " + absoluteNumber);


        // declare variables here
        // then code solution
        // then use System.out.println() to display results // Question 2:
        // declare variables here
        // then code solution
        // then use System.out.println() to display results // Question 2:
        // declare variables here
        // then code solution
        // then use System.out.println() to display results // Question 2:
        // declare variables here
        // then code solution
        // then use System.out.println() to display results // Question 2:
        // declare variables here
        // then code solution
        // then use System.out.println() to display results // Question 2:
        // declare variables here
        // then code solution
        // then use System.out.println() to display results // Question 2:
        // declare variables here
        // then code solution
        // then use System.out.println() to display results // Question 2:
        // declare variables here
        // then code solution
        // then use System.out.println() to display results // Question 2:
        // declare variables here
        // then code solution
        // then use System.out.println() to display results
    }
}
