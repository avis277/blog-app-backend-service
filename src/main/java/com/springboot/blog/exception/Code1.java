package com.springboot.blog.exception;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Code1 {
    public static void main(String[] args) {
        //aabcdd
        String str = "This is a test test string with some some duplicate duplicate words";
        String[] strArr = str.split("\\s+");


//        List<Character> list =  (cArr).stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
//                .entrySet().stream().filter(e -> e.getValue()>1).map(e -> e.getKey())
//                    .collect(Collectors.toList());
    }
}
