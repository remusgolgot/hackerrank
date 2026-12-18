package adventofcode.aoc2026.day5;

import java.util.HashSet;
import java.util.Set;

public class Main {

    public static void main(String[] args) {

        String buttons = "[6] [bksp] [*8] [9] [1->9] [0->4] [/3] [*9] [oct]";

        String[] ss = buttons.split(" ");
        Set<Integer> setResult = new HashSet<>();
        setResult.add(0);

        for (int i = 0; i < ss.length; i++) {
            for (int j = 0; j < ss.length; j++) {
                for (int k = 0; k < ss.length; k++) {
                    String but1 = ss[i];
                    String but2 = ss[j];
                    String but3 = ss[k];
                    int value = 0;
                    value = pushButton(but1, value);
                    value = pushButton(but2, value);
                    value = pushButton(but3, value);
                    setResult.add(value);
                }
            }
        }

        long sum = 0;
        for (Integer i : setResult) {
            sum += i;
        }
        System.out.println(sum);

    }

    private static int pushButton(String button, int value) {

        if (button.equals("[oct]")) {
            return Integer.parseInt(Integer.toOctalString(value));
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
            return value * Integer.parseInt(a);
        }

        String a = button.replace("[", "").replace("]", "");

        return value * 10 + Integer.parseInt(a);
    }
}
