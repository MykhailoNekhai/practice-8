package ua.uni.second;

import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Second {

    public static void main(String[] args) {

    }

    public static <T> T firstOrNull(List<T> list) {
        if (list.isEmpty()) {
            return null;
        } else {
            return list.get(0);
        }
    }

    public static double sum(List<? extends Number> list) {
        double sum = 0;
        for (int i = 0; i < list.size(); i++) {
            sum += list.get(i).doubleValue();


        }

        return sum;
    }

    public static void addDefaultIds(List<? super Integer> list) {
        list.add(1);
        list.add(2);
        list.add(3);

    }
}