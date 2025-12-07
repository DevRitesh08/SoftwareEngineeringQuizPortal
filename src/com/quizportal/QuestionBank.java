package com.quizportal;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class QuestionBank {

    private static final Map<QuizCategory, List<Question>> questions = new EnumMap<>(QuizCategory.class);

    static {
        initAlgorithms();
        initDataStructures();
        initSystemDesign();
        initJavaProgramming();
    }

    private static void initAlgorithms() {
        List<Question> list = new ArrayList<>();
        list.add(new Question(
                "What is the time complexity of binary search?",
                new String[]{"O(n)", "O(n^2)", "O(log n)", "O(1)"},
                2));
        list.add(new Question(
                "Which sorting algorithm has the best worst-case time complexity?",
                new String[]{"Bubble Sort", "Merge Sort", "Quick Sort", "Insertion Sort"},
                1));
        list.add(new Question(
                "What does 'Big O' notation describe?",
                new String[]{"Average case", "Best case", "Worst case", "Space complexity"},
                2));
        list.add(new Question(
                "Which data structure is used for Breadth-First Search?",
                new String[]{"Stack", "Queue", "Tree", "Graph"},
                1));
        list.add(new Question(
                "What is the main principle of dynamic programming?",
                new String[]{"Greedy choice", "Divide and conquer", "Overlapping subproblems", "Backtracking"},
                2));
        questions.put(QuizCategory.ALGORITHMS, list);
    }

    private static void initDataStructures() {
        List<Question> list = new ArrayList<>();
        list.add(new Question(
                "Which of the following is a linear data structure?",
                new String[]{"Array", "Graph", "Tree", "Hash Table"},
                0));
        list.add(new Question(
                "Which data structure follows the LIFO (Last In, First Out) principle?",
                new String[]{"Queue", "Stack", "Linked List", "Tree"},
                1));
        list.add(new Question(
                "Which of the following is NOT a dynamic data structure?",
                new String[]{"Array", "Linked List", "Stack", "Queue"},
                0));
        list.add(new Question(
                "What are the nodes in a tree that have no children called?",
                new String[]{"Root nodes", "Leaf nodes", "Parent nodes", "Sibling nodes"},
                1));
        list.add(new Question(
                "Which data structure is mainly used for implementing recursion?",
                new String[]{"Queue", "Stack", "Array", "Linked List"},
                1));
        questions.put(QuizCategory.DATA_STRUCTURES, list);
    }

    private static void initSystemDesign() {
        List<Question> list = new ArrayList<>();
        list.add(new Question(
                "How to handle increased traffic?",
                new String[]{"Scale Up", "Scale Out", "Load Balance", "Cache Data"},
                1));
        list.add(new Question(
                "What improves database read speed?",
                new String[]{"Sharding DB", "Indexing", "Replication", "Caching"},
                1));
        list.add(new Question(
                "Which principle ensures data consistency?",
                new String[]{"CAP Theorem", "ACID", "BASE", "SOLID"},
                1));
        list.add(new Question(
                "What is used for temporary storage?",
                new String[]{"SQL DB", "NoSQL DB", "Redis", "Blob Store"},
                2));
        list.add(new Question(
                "How to manage microservices communication?",
                new String[]{"REST API", "GraphQL", "Message Queue", "RPC"},
                2));
        questions.put(QuizCategory.SYSTEM_DESIGN, list);
    }

    private static void initJavaProgramming() {
        List<Question> list = new ArrayList<>();
        list.add(new Question(
                "Which is a Java keyword?",
                new String[]{"class", "object", "null", "main"},
                0));
        list.add(new Question(
                "What is the root class?",
                new String[]{"Class", "Object", "String", "System"},
                1));
        list.add(new Question(
                "Which collection is ordered?",
                new String[]{"Set", "List", "Map", "Queue"},
                1));
        list.add(new Question(
                "How to handle exceptions?",
                new String[]{"try-catch", "if-else", "for-loop", "switch"},
                0));
        list.add(new Question(
                "What is an immutable type?",
                new String[]{"String", "Array", "Date", "List"},
                0));
        questions.put(QuizCategory.JAVA_PROGRAMMING, list);
    }

    public static List<Question> getQuestionsForCategory(QuizCategory category) {
        return questions.get(category);
    }
}
