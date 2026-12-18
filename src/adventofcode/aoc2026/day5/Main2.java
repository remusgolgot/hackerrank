package adventofcode.aoc2026.day5;

import java.util.HashSet;
import java.util.Set;

public class Main2 {

    public static void main(String[] args) {

        String buttons = "[6] [bksp] [*8] [9] [1->9] [0->4] [/3] [*9] [oct]";

        String[] ss = buttons.split(" ");
        Set<Integer> setResult = new HashSet<>();
        setResult.add(0);

        Set<Integer> toVisit = new HashSet<>();
        toVisit.add(0);

        while (true) {
            Set<Integer> nextVisit = new HashSet<>();
            for (Integer i : toVisit) {
                for (String s : ss) {
                    int x1 = pushButton(s, i);
                    if (!setResult.contains(x1)) {
                        setResult.add(x1);
                        nextVisit.add(x1);
                    }
                    if (!setResult.contains(x1)) {
                        setResult.add(x1);
                        nextVisit.add(x1);
                    }
                }
            }
            if (nextVisit.isEmpty()) {
                break;
            }
            toVisit.clear();
            toVisit.addAll(nextVisit);
        }

        long sum = 0;
        for (Integer i : setResult) {
            sum += i;
        }
        System.out.println(sum);

    }

    private static int pushButton(String button, int value) {

        if (button.equals("[oct]")) {
            int i = Integer.parseInt(Integer.toOctalString(value));
            return i < 10000 ? i : value;
        }
        if (button.equals("[bksp]")) {
            if (value < 10) {
                return 0;
            } else {
                value = value / 10;
                return value;
            }
        }
        if (button.contains("->")) {
            String s = Integer.toString(value);
            String a = button.replace("[", "").replace("]", "").split("->")[0];
            String b = button.replace("[", "").replace("]", "").split("->")[1];
            s = s.replaceAll(a, b);
            return Integer.parseInt(s);
        }
        if (button.contains("/")) {
            String a = button.replace("[", "").replace("]", "").split("/")[1];
            return value / Integer.parseInt(a);
        }
        if (button.contains("*")) {
            String a = button.replace("[", "").replace("]", "").split("\\*")[1];
            int i = value * Integer.parseInt(a);
            return i < 10000 ? i : value;
        }

        String a = button.replace("[", "").replace("]", "");
        if (value < 1000) {
            return value * 10 + Integer.parseInt(a);
        } else {
            return value;
        }
    }
}
