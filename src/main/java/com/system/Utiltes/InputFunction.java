package com.system.Utiltes;

import java.util.InputMismatchException;
import java.util.Scanner;

public class InputFunction {
    static Scanner input = new Scanner(System.in);

    public static int yesOrNoInput() {
        int answer = 0;
        boolean flag = true;
        System.out.println("1 for YES --- 0 for NO : ");
        while (flag) {
            answer = (int) inputChecker("1 for YES --- 0 for NO");
            if (answer == 1 || answer == 0)
                flag = false;
            else
                System.out.println("wrong input !!!!! try again" + "\n" + "1 for YES --- 0 for NO : ");

        }
        return answer;
    }

    public static double inputChecker(String message) {
        double answer = 0;
        message = "\"" + message + "\"";
        boolean flag = true;
        while (flag) {
            try {
                answer = input.nextDouble();
                flag = false;
            } catch (InputMismatchException ex) {
                System.out.println("wrong input !!!!! try again " + message);
                input.next();
            }
        }
        return answer;
    }

    public static String inputString(String message) {
        String answer = "";
        Scanner input = new Scanner(System.in);
        System.out.println(message);
        return answer = input.nextLine();
    }

    public static String dateInput() {
        String date = "";
        while (true) {
            System.out.println("enter the year : ");
            int y = (int) inputChecker("must be numbers");
            if (y >= 1980 && y <= 2020) {
                date += y+"-";
                break;
            }
        }
        while (true) {
            System.out.println("enter the month : ");
            int m = (int) inputChecker("must be numbers");
            if (m >= 1 && m <= 12) {
                if (m <= 9) {
                    date += "0" + m + "-";
                    break;
                } else {
                    date += m + "-";
                    break;
                }
            }
        }
        while (true) {
            System.out.println("enter the day : ");
            int d = (int) inputChecker("must be numbers");
            if (d >= 1 && d <= 7) {
                date += "0" + d ;
                break;
            }
        }
        return date;
    }

    public static void main(String[] args) {

    }
}



