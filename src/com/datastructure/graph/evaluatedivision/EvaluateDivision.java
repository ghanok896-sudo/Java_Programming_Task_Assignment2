package com.datastructure.graph.evaluatedivision;

import java.util.*;

public class EvaluateDivision {

    private static class GraphEdge {

        String destinationVariable;  // a->b
        double divisionValue; // a/b=2(stores Edges weight)

        GraphEdge(String destinationVariable, double divisionValue) {
            this.destinationVariable = destinationVariable;
            this.divisionValue = divisionValue;
        }
    }

    private Map<String, List<GraphEdge>> graph;

    public EvaluateDivision() {
        graph = new HashMap<>();
    }   

    public void buildGraph(List<List<String>> equations,
                           double[] values) {     
    	                         //equations[[a,b],[b,c]] values[2,3]

        for (int index = 0; index < equations.size(); index++) {

            String numerator = equations.get(index).get(0);
            String denominator = equations.get(index).get(1);

            double value = values[index];

            graph.putIfAbsent(numerator, new ArrayList<>());
            graph.putIfAbsent(denominator, new ArrayList<>());

            graph.get(numerator)
                    .add(new GraphEdge(denominator, value));

            graph.get(denominator)
                    .add(new GraphEdge(numerator, 1.0 / value));
        }
    }

    public double[] evaluateQueries(List<List<String>> queries) {

        double[] answers = new double[queries.size()];

        for (int index = 0; index < queries.size(); index++) {

            String source = queries.get(index).get(0);
            String destination = queries.get(index).get(1);

            if (!graph.containsKey(source)
                    || !graph.containsKey(destination)) {

                answers[index] = -1.0;
            }
            else if (source.equals(destination)) {

                answers[index] = 1.0;
            }
            else {

                Set<String> visitedVariables = new HashSet<>();

                answers[index] =
                        depthFirstSearch(source,
                                         destination,
                                         1.0,
                                         visitedVariables);
            }
        }

        return answers;
    }

    private double depthFirstSearch(String currentVariable,
                                    String targetVariable,
                                    double currentProduct,
                                    Set<String> visitedVariables) {

    	//DFS current=a target=c product=1 visited={} 
        if (currentVariable.equals(targetVariable)) {
            return currentProduct;
        }

        visitedVariables.add(currentVariable);

        for (GraphEdge graphEdge : graph.get(currentVariable)) {

            if (!visitedVariables.contains(
                    graphEdge.destinationVariable)) {

                double answer =
                        depthFirstSearch(
                                graphEdge.destinationVariable,
                                targetVariable,
                                currentProduct
                                        * graphEdge.divisionValue,
                                visitedVariables);

                if (answer != -1.0) {
                    return answer;
                }
            }
        }

        return -1.0;
    }
}