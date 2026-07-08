package com.datastructure.graph.evaluatedivision;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class EvaluateDivisionDemo {

    public static void main(String[] args) {

        List<List<String>> equations = new ArrayList<>();

        equations.add(Arrays.asList("a", "b"));
        equations.add(Arrays.asList("b", "c"));

        double[] values = {2.0, 3.0};

        List<List<String>> queries = new ArrayList<>();

        queries.add(Arrays.asList("a", "c"));
        queries.add(Arrays.asList("b", "a"));
        queries.add(Arrays.asList("a", "e"));
        queries.add(Arrays.asList("a", "a"));
        queries.add(Arrays.asList("x", "x"));

        EvaluateDivision evaluateDivision =
                new EvaluateDivision();

        evaluateDivision.buildGraph(equations, values);

        double[] answers =
                evaluateDivision.evaluateQueries(queries);

        System.out.println("Output");

        for (double answer : answers) {
            System.out.println(answer);
        }
    }
}