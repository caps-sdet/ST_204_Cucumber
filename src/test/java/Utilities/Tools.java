package Utilities;

import com.github.javafaker.Faker;

public class Tools {

    public static Faker faker = new Faker();

    public static void wait(int sn){
        try {
            Thread.sleep(sn*1000);
        }catch (InterruptedException e){
            throw new RuntimeException(e);
        }
    }
}
