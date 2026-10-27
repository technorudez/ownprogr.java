package config;

import java.util.Scanner;//scanner class existing import ki

public class baarbaar{
    public static Scanner sc = new Scanner(System.in);
//Scanner class public kiya and static so that directly variable se access then system in reads input
    public static int id = 1;
    public static String nmReg = "^[a-zA-Z ]{3,}$";
    public static String nmErr = "plz enter atleast 3 characters.";
    public static String numReg = "^[0-9]{10}$";
    public static String numErr = "plz enter 10 digit number.";
}