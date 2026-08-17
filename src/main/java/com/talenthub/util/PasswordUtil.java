package com.talenthub.util;

public class PasswordUtil {

    public static String encryptPassword(String password) {

        return password;

    }

    public static boolean verifyPassword(String inputPassword,
                                         String databasePassword) {

        return inputPassword.equals(databasePassword);

    }

}