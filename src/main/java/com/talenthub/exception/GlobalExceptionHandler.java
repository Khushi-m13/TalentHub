package com.talenthub.exception;

public class GlobalExceptionHandler {

    public static void handleException(Exception e) {

        System.out.println("====================================");
        System.out.println("TalentHub Exception");
        System.out.println("Message : " + e.getMessage());
        System.out.println("====================================");

        e.printStackTrace();
    }

}