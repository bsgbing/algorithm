package com.bing.algorithm.test;

import com.bing.algorithm.config.enumConfig.ProcessingMode;
import com.bing.algorithm.service.StringProcessor;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Consumer;

/**
 * @author zengweiyuan
 * check is any case make function exception or program down.
 * problem: string tooooo long Java heap space,resolve: limitd input length.
 */
public class RandomValidator {

    public static final Set<String> RESULT_SET = new HashSet<>();
    public static final Set<String> RESULT_SET2 = new HashSet<>();

    public static void validate(String input, String expectedReplace) {
        StringProcessor.processString(input, ProcessingMode.REPLACE);
        ResultIsRightValidator.processString(input);
    }

    public static void main(String[] args) {
        for (int i = 0; i < 5120; i++) {
            String randomString = generateThreadSafeString(new Random().nextInt(256));
            validate(randomString, null);
        }
        if (RESULT_SET.equals(RESULT_SET2)){
            System.out.println("all result is equals");
        }else{
            System.out.println("all result is not equals");
        }
    }

    private static final String CHAR_SET = "abcdefghijklmnopqrstuvwxyz";

    public static String generateThreadSafeString(int length) {
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            int index = ThreadLocalRandom.current().nextInt(CHAR_SET.length());
            sb.append(CHAR_SET.charAt(index));
        }
        return sb.toString();
    }

}