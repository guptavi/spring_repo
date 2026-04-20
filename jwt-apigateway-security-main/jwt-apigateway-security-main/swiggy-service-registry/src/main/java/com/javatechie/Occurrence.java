package com.javatechie;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Occurrence {
    public static void main(String[] args) {
        int  arr [] = new int [] {2,4,4,5,1,5,3,1,10,15,20,9};

        Map<Integer,Integer> occurrence = new HashMap<>();
        for(int num : arr){
            occurrence.put(num,occurrence.getOrDefault(num,0)+1);
        }

        System.out.println(occurrence);


        //remove duplicates
        //print natural order
        //square of remaining order.
        //print the no which is > 5

        List<Integer> removeDuplicates = Arrays.stream(arr)
                                        .distinct()
                                        .boxed().collect(Collectors.toList());

        List<Integer> naturalOrder = Arrays.stream(arr)
                            .sorted()
                            .boxed()
                            .collect(Collectors.toList());

       List<Integer> squaredNo= Arrays.stream(arr)
                .map(n->n*n).boxed().collect(Collectors.toList());

        List<Integer> greaterThanFive =
                Arrays.stream(arr)
                        .distinct()
                        .sorted()
                        .map(n->n*n)
                        .filter(n -> n > 5)
                        .boxed()
                        .collect(Collectors.toList());

        System.out.println(greaterThanFive);
    }
}

