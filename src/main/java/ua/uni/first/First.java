package ua.uni.first;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class First {
    public static void main(String[] args) {
        List incorect =  new ArrayList();
        incorect.add("example");
        incorect.add(5);
        String s1 = (String) incorect.get(0);
        try {

            String s2 =(String) incorect.get(1);
        }
        catch (ClassCastException e){
            System.out.println("s2 is not string");

        }

        List<String> list = new ArrayList();
        list.add("example");
        //list.add(5);
        String s3 =  list.get(0);
        String s4 =  list.get(1);

        // List без параметра може зберігати будь який тип, тому може бути ClassCastEx
        // якшо був вказаний не той тип,а <String> забороняє збергіати інші типи крім вказаного

    }
}