package com.bing.algorithm.service;

import com.bing.algorithm.config.AlgorithmConfig;
import com.bing.algorithm.config.enumConfig.ProcessingMode;
import com.bing.algorithm.test.RandomValidator;

/**
 * @author zengweiyuan
 *
 * REPLACE Mode String Processor
 */
public class StringProcessor {

    /**
     * handle continues to appear char in string.
     *
     * although some code is seemed support REMOVE mode , but mixin REPLACE mode code,it causes many bugs.
     * only support REPLACE mode , REMOVE mode should be written in other function.
     *
     * @param input input string.
     * @param mode  process mode.
     * @return after process string result.
     */
    public static String processString(String input, ProcessingMode mode) {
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
            char leftCharPointer = result.charAt(0);
            int count = 1;
            //defined left right pointer may be easy to get it,if u familiar with c/cpp.
            int rightPointerIndex;
            StringBuilder tempResult = new StringBuilder();


            //if string length is 2 or 3 is not necessary calc.
            for (int i = 1; i < result.length(); i++) {
                //calc char continues to appear times.
                char rightCharPointer = result.charAt(i);
                rightPointerIndex = i;
                if (rightCharPointer == leftCharPointer) {
                    count++;
                    //up to repeatThreshold,according to mode do REPLACE OR REMOVE.
                    if (count == 3) {
                        //only append or replace&&append.
                        appendChar(tempResult, leftCharPointer, count, mode, rightPointerIndex, result);
                        //complete this round handle,break it and go next round.
                        break;
                    }
                } else {
                    //only append or replace&&append.
                    appendChar(tempResult, leftCharPointer, count, mode, rightPointerIndex, result);
                    //not same char,reset some var .
                    leftCharPointer = rightCharPointer;
                    count = 1;
                }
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

    /**
     * handle only append or replace && append char
     *
     * @param result result string in stringBuilder
     * @param c      which char will be appended
     * @param count  char continue appear times
     * @param mode   process mode remove or replace
     */
    private static void appendChar(StringBuilder result, char c, int count, ProcessingMode mode, int rightPointerIndex, StringBuilder input) {
        if (count < AlgorithmConfig.repeatThreshold) {
            // if char not continue smaller or equal repeatThreshold,append it.
            for (int i = 0; i < count; i++) {
                result.append(c);
            }
        } else if (mode == ProcessingMode.REPLACE) {
            // if char continue bigger repeatThreshold and REPLACE mode,use char ASCII code minus 1 instead.
            // case one: c is 'a',can't be minus.
            // other case: c can be minus.
            if (c != 'a') {
                char replacement = (char) (c - 1);
                result.append(replacement);
                result.append(input.substring(rightPointerIndex + 1));
                String resultStr = result + "," + c + c + c + " is replaced by " + replacement;
                System.out.println(resultStr);
                RandomValidator.RESULT_SET.add(resultStr);
            } else {
                result.append(input.substring(rightPointerIndex + 1));
                System.out.println(result);
                RandomValidator.RESULT_SET.add(result.toString());
            }
        }else{
            // if REMOVE mode,noting to do.
            result.append(input.substring(rightPointerIndex + 1));
            System.out.println(result);
        }
        // include all situation.
    }
}
