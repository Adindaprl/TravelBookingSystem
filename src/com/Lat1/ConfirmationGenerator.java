package com.Lat1;

import java.util.Random;

public final class ConfirmationGenerator {

    private ConfirmationGenerator(){}

    public static int generate(){

        Random random = new Random();

        return 100000 +
                random.nextInt(900000);
    }
}