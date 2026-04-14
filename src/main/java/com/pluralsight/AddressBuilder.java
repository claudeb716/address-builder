package com.pluralsight;

import java.util.Scanner;

public class AddressBuilder {
    public static void main(String[] args) {
        Scanner myScanner = new Scanner(System.in);

        String fullName = fullNameInfo().toString();
        System.out.println("Billing Street: ");
        String bs = myScanner.nextLine();

        System.out.println("Billing City: ");
        String bc = myScanner.nextLine();
        System.out.println("Billing State: ");
        String bS = myScanner.nextLine();

        System.out.println("Billing Zip: ");
        String bz = myScanner.nextLine();

        System.out.println("Shipping Street: ");
        String ss = myScanner.nextLine();

        System.out.println("Shipping City: ");
        String sc = myScanner.nextLine();

        System.out.println("Shipping State: ");
        String sS = myScanner.nextLine();

        System.out.println("Shipping Zip: ");
        String sz = myScanner.nextLine();
//Address String
        StringBuilder addressBuilder = new StringBuilder();
        addressBuilder.append("Billing Address: \n");
        addressBuilder.append(bs).append("\n");
        addressBuilder.append(bc).append(", ");
        addressBuilder.append(bS).append(" ");
        addressBuilder.append(bz).append("\n\n");

        addressBuilder.append("Shipping Address: \n");
        addressBuilder.append(ss).append("\n");
        addressBuilder.append(sc).append(", ");
        addressBuilder.append(sS).append(" ");
        addressBuilder.append(sz).append("\n");

        String abString = addressBuilder.toString();

        System.out.println("Customer Information:\n\n " + fullName + "\n\n" + abString);
    }
public static String fullNameInfo() {
    Scanner myScanner = new Scanner(System.in);
    StringBuilder sb = new StringBuilder();

    System.out.println("Enter First Name: ");
    String firstName = myScanner.nextLine();

    System.out.println("Enter Last Name: ");
    String lastName = myScanner.nextLine();

    sb.append(firstName);
    sb.append(" ");
    sb.append(lastName);

    return sb.toString();

}
}
