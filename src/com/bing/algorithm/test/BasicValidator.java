package com.bing.algorithm.test;

import com.bing.algorithm.config.enumConfig.ProcessingMode;
import com.bing.algorithm.service.StringProcessor;

/**
 * @author zengweiyuan
 * check basic case is right.
 */
public class BasicValidator {
    public static void validate(String input, String expectedReplace) {
        String actualReplace = StringProcessor.processString(input, ProcessingMode.REPLACE);

        if (!actualReplace.equals(expectedReplace)) {
            throw new AssertionError("REPLACE MODE VALIDATE FAILED: INPUT=" + input + " EXCEPTED=" + expectedReplace + " ACTUAL=" + actualReplace);
        }
    }

    public static void main(String[] args) {
        validate("hhqcfawtpollppdbdlaykmxndidunikrzzmgtwhtpcdmdbduvaunqfxgsvuhnxjcpbcunyvfbcpuikdaxxgiayflxwzwbngpqcvlagrgqs", "d");
        validate("abcccbad", "d");
        validate("", "");
        validate("a", "a");
        validate("aaaa", "a");
        validate("bbbbb", "a");
    }
}