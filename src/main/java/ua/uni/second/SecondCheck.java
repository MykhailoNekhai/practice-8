package ua.uni.second;

import java.util.ArrayList;
import java.util.List;

import static ua.uni.second.Second.firstOrNull;
import static ua.uni.second.Second.sum;
import static ua.uni.second.Second.addDefaultIds;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class SecondCheck {
    public static void main(String[] args) {

            List<String> words = new ArrayList<>();
            words.add("hello");
            words.add("world");
            words.add("");
            System.out.println(firstOrNull(words));

            List<Integer> numbers = new ArrayList<>();
            numbers.add(10);
            numbers.add(20);
            numbers.add(30);
            System.out.println("sum" +sum(numbers));

            List<Integer> n = new ArrayList<>();
            addDefaultIds(n);
            System.out.println(n);
    }
}