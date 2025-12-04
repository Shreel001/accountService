package com.bankingApp.accountService.Utility;

import java.util.Random;

public class UniqueNumber {

    public static int generateUniqueNumber(){
        Random random = new Random();
        int min = 1000000;
        int max = 9999999;
        int uniqueNumber = random.nextInt(max - min + 1) + min;

        return uniqueNumber;
    }

}