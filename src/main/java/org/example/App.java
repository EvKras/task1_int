package org.example;


import classes.CustomHashMap;

public class App {
    public static void main(String[] args) {
        CustomHashMap<String, Integer> map = new CustomHashMap<>();

        map.put("apple", 10);
        map.put("banana", 20);
        map.put("orange", 30);

        System.out.println("apple: " + map.get("apple"));
        System.out.println("banana: " + map.get("banana"));

        map.remove("banana");
        System.out.println("banana after remove: " + map.get("banana"));

        map.printMap();
    }
}
