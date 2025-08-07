package com.api1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class A {
    public static void main(String[] args) {
        List<Employee> data = Arrays.asList(
                new Employee(1, "mike", 5000),
                new Employee(2, "hike", 4000),
                new Employee(3, "nike", 5000)
        );
        Map<Integer, List<Employee>> newData = data.stream().collect(Collectors.groupingBy(e -> e.getSal()));
        System.out.println(newData);


    }
    }

