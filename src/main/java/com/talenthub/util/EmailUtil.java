package com.talenthub.util;

public class EmailUtil {

    public static void sendEmail(String to,
                                 String subject,
                                 String message) {

        System.out.println("----------------------------------");
        System.out.println("Email Sent");
        System.out.println("To : " + to);
        System.out.println("Subject : " + subject);
        System.out.println("Message : " + message);
        System.out.println("----------------------------------");

    }

}