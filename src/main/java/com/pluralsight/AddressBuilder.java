package com.pluralsight;

import java.util.Scanner;

public class AddressBuilder {
    public static void main(String[] args) {
        Scanner myScanner = new Scanner(System.in);

        String fullName = fullNameInfo().toString();
//        String customerBillingInfo = billingInfo(StringBuilder).tostring();
        System.out.println("Customer Information:\n " + fullName);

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
//    public static String billingInfo (StringBuilder theString){
//        StringBuilder theString = new StringBuilder();
//}
}
