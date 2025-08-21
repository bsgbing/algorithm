package com.bing.algorithm.test;

import com.bing.algorithm.config.enumConfig.ProcessingMode;
import com.bing.algorithm.service.StringProcessor;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

/**
 * @author zengweiyuan
 * write same function using different algorithms and compare result is equals.
 *
 */
public class ResultIsRightValidator {

    public static void main(String[] args) {

        System.out.println("<<<================================>>>");
        processString("abcccbad");
        System.out.println("<<<================================>>>");
        processString("");
        System.out.println("<<<================================>>>");
        processString("a");
        System.out.println("<<<================================>>>");
        processString("aaaa");
        System.out.println("<<<================================>>>");
        processString("bbbbb");
        System.out.println("<<<================================>>>");
        processString("abcdefggg");
    }

    public static String processString(String input) {
        //basic case,don't out of border.
        if (input == null || input.isEmpty()) {
            return input;
        }

        //basic case,string smaller 3 length.
        if (input.length() == 1 || input.length() == 2){
            return input;
        }

        //defined some var,such as result,used in calc and so on.
        StringBuilder result = new StringBuilder(input);
        boolean changed;

        do {
            //also defined some var used in calc and init it.
            changed = false;
            StringBuilder tempResult = new StringBuilder();

            int pointA = 0;
            int pointB = 1;
            int pointC = 2;

            for (int i = 0; i < result.length() - 2; i++) {
                char charA = result.charAt(pointA);
                char charB = result.charAt(pointB);
                char charC = result.charAt(pointC);

                if (charA == charB && charB == charC){
                    //'a' can't be minus,nothing to do.
                    if (charA != 'a') {
                        char replacement = (char) (charA - 1);
                        tempResult.append(replacement);
                        tempResult.append(result.substring(pointC + 1));
                        String resultStr = tempResult + "," + charA + charA + charA + " is replaced by " + replacement;
                        System.out.println(resultStr);
                        RandomValidator.RESULT_SET2.add(resultStr);
                        break;
                    } else {
                        tempResult.append(result.substring(pointC + 1));
                        System.out.println(tempResult);
                        RandomValidator.RESULT_SET2.add(tempResult.toString());
                        break;
                    }
                }else{
                    tempResult.append(result.charAt(pointA));
                }

                pointA++;
                pointB++;
                pointC++;
            }

            //tempResult not equal result,it means string is newest.
            //set check is chane,go on handle. go go go. until string not change.
            if (!tempResult.toString().equals(result.toString())) {
                changed = true;
                if (tempResult.isEmpty()){
                    return result.toString();
                }
                result = tempResult;
            }
        } while (changed);

        return result.toString();
    }
}