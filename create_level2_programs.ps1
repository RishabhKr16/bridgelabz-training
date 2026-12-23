$p = "D:\bridgelabz-training\src\main\java\com\capgemini\training\programmingelement"
$files = @{
"OddEvenNumbers.java" = @"
package com.capgemini.training.programmingelement;
import java.util.Scanner;
public class OddEvenNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a natural number: ");
        int number = sc.nextInt();
        if (number < 1) { System.out.println("Invalid input"); return; }
        for (int i = 1; i <= number; i++) System.out.println(i + (i % 2 == 0 ? " is even" : " is odd"));
    }
}
"@
"EmployeeBonus.java" = @"
package com.capgemini.training.programmingelement;
import java.util.Scanner;
public class EmployeeBonus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter salary: ");
        double salary = sc.nextDouble();
        System.out.print("Enter years of service: ");
        int years = sc.nextInt();
        double bonus = years > 5 ? salary * 0.05 : 0;
        System.out.println("Bonus amount: " + bonus);
    }
}
"@
"MultiplicationTable.java" = @"
package com.capgemini.training.programmingelement;
import java.util.Scanner;
public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int number = sc.nextInt();
        for (int i = 6; i <= 9; i++) System.out.println(number + " * " + i + " = " + (number * i));
    }
}
"@
"FizzBuzzFor.java" = @"
package com.capgemini.training.programmingelement;
import java.util.Scanner;
public class FizzBuzzFor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int number = sc.nextInt();
        if (number < 1) { System.out.println("Invalid input"); return; }
        for (int i = 1; i <= number; i++) {
            if (i % 15 == 0) System.out.println("FizzBuzz");
            else if (i % 3 == 0) System.out.println("Fizz");
            else if (i % 5 == 0) System.out.println("Buzz");
            else System.out.println(i);
        }
    }
}
"@
"FizzBuzzWhile.java" = @"
package com.capgemini.training.programmingelement;
import java.util.Scanner;
public class FizzBuzzWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int number = sc.nextInt();
        if (number < 1) { System.out.println("Invalid input"); return; }
        int i = 1;
        while (i <= number) {
            if (i % 15 == 0) System.out.println("FizzBuzz");
            else if (i % 3 == 0) System.out.println("Fizz");
            else if (i % 5 == 0) System.out.println("Buzz");
            else System.out.println(i);
            i++;
        }
    }
}
"@
"YoungestTallestFriends.java" = @"
package com.capgemini.training.programmingelement;
import java.util.Scanner;
public class YoungestTallestFriends {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] names = {"Amar", "Akbar", "Anthony"};
        int[] ages = new int[3];
        double[] heights = new double[3];
        for (int i = 0; i < 3; i++) {
            System.out.print("Enter age of " + names[i] + ": ");
            ages[i] = sc.nextInt();
            System.out.print("Enter height of " + names[i] + ": ");
            heights[i] = sc.nextDouble();
        }
        int youngest = 0, tallest = 0;
        for (int i = 1; i < 3; i++) {
            if (ages[i] < ages[youngest]) youngest = i;
            if (heights[i] > heights[tallest]) tallest = i;
        }
        System.out.println("Youngest: " + names[youngest]);
        System.out.println("Tallest: " + names[tallest]);
    }
}
"@
"FactorsFor.java" = @"
package com.capgemini.training.programmingelement;
import java.util.Scanner;
public class FactorsFor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int number = sc.nextInt();
        if (number < 1) { System.out.println("Invalid input"); return; }
        for (int i = 1; i < number; i++) if (number % i == 0) System.out.println(i);
    }
}
"@
"FactorsWhile.java" = @"
package com.capgemini.training.programmingelement;
import java.util.Scanner;
public class FactorsWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int number = sc.nextInt();
        if (number < 1) { System.out.println("Invalid input"); return; }
        int i = 1;
        while (i < number) {
            if (number % i == 0) System.out.println(i);
            i++;
        }
    }
}
"@
"GreatestFactorFor.java" = @"
package com.capgemini.training.programmingelement;
import java.util.Scanner;
public class GreatestFactorFor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int number = sc.nextInt();
        if (number < 1) { System.out.println("Invalid input"); return; }
        int greatestFactor = 1;
        for (int i = number - 1; i >= 1; i--) {
            if (number % i == 0) { greatestFactor = i; break; }
        }
        System.out.println("Greatest factor: " + greatestFactor);
    }
}
"@
"GreatestFactorWhile.java" = @"
package com.capgemini.training.programmingelement;
import java.util.Scanner;
public class GreatestFactorWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int number = sc.nextInt();
        if (number < 1) { System.out.println("Invalid input"); return; }
        int greatestFactor = 1, counter = number - 1;
        while (counter >= 1) {
            if (number % counter == 0) { greatestFactor = counter; break; }
            counter--;
        }
        System.out.println("Greatest factor: " + greatestFactor);
    }
}
"@
"MultiplesBelow100For.java" = @"
package com.capgemini.training.programmingelement;
import java.util.Scanner;
public class MultiplesBelow100For {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive integer below 100: ");
        int number = sc.nextInt();
        if (number < 1 || number >= 100) { System.out.println("Invalid input"); return; }
        for (int i = 100; i >= 1; i--) {
            if (i % number == 0) { System.out.println(i); continue; }
        }
    }
}
"@
"PowerFor.java" = @"
package com.capgemini.training.programmingelement;
import java.util.Scanner;
public class PowerFor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter base: ");
        int number = sc.nextInt();
        System.out.print("Enter non-negative power: ");
        int power = sc.nextInt();
        if (number < 1 || power < 0) { System.out.println("Invalid input"); return; }
        int result = 1;
        for (int i = 1; i <= power; i++) result *= number;
        System.out.println("Result: " + result);
    }
}
"@
"MultiplesBelow100While.java" = @"
package com.capgemini.training.programmingelement;
import java.util.Scanner;
public class MultiplesBelow100While {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive integer below 100: ");
        int number = sc.nextInt();
        if (number < 1 || number >= 100) { System.out.println("Invalid input"); return; }
        int counter = 100;
        while (counter > 1) {
            if (counter % number == 0) { System.out.println(counter); counter--; continue; }
            counter--;
        }
    }
}
"@
"PowerWhile.java" = @"
package com.capgemini.training.programmingelement;
import java.util.Scanner;
public class PowerWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter base: ");
        int number = sc.nextInt();
        System.out.print("Enter non-negative power: ");
        int power = sc.nextInt();
        if (number < 1 || power < 0) { System.out.println("Invalid input"); return; }
        int result = 1, counter = 0;
        while (counter != power) { result *= number; counter++; }
        System.out.println("Result: " + result);
    }
}
"@
}
foreach ($file in $files.GetEnumerator()) {
    Set-Content -Path (Join-Path $p $file.Key) -Value $file.Value -Encoding UTF8
}
Write-Host "Created 14 Level 2 Java programs."
