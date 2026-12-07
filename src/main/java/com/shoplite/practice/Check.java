package com.shoplite.practice;

public class Check {

    private Check() {
    }

    public static void check(String testName, long expected, long actual) {
        if (expected == actual) {
            System.out.println("PASS  " + testName);
        } else {
            System.out.println("FAIL  " + testName + ": expected " + expected + " but got " + actual);
        }
    }
}