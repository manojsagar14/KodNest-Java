package userinput;

import java.util.Scanner;

public class nextline {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your Age :");
        int age = sc.nextInt();
        System.out.println("Your age is : " + age);

        System.out.println("Enter your Height");
        float height = sc.nextFloat();
        System.out.println("Your height is : " + height);

        sc.nextLine();

        System.out.println("Enter your Name");
        String name = sc.nextLine();
        System.out.println("Your name is : " + name);
        sc.close();
    }
}
