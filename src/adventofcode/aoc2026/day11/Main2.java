package adventofcode.aoc2026.day11;

public class Main2 {

    public static void main(String[] args) {

        String s = "acc = acc + 48 if acc < 460\n" +
                "acc = 1538 - acc\n" +
                "acc = 2109 - acc if acc > 1055\n" +
                "acc = acc + 513\n" +
                "acc = acc + -8 if acc > 1554\n" +
                "acc = 3937 - acc\n" +
                "acc = 4773 - acc if acc > 2385\n" +
                "acc = acc + 1 if acc > 2380\n" +
                "acc = 4765 - acc if acc < 2382\n" +
                "acc = acc + -1 if acc < 2384\n" +
                "acc = 4769 - acc if acc < 2385\n" +
                "acc = acc + -359";

        String[] ss = s.split("\n");

        long acc = 40;

        for (String str : ss) {
            System.out.println(acc);
            System.out.println(str);
            str = str.replace("acc = ","");
            if (!str.contains("if")) {
                if (str.startsWith("acc")) {
                    long x = Long.parseLong(str.split("\\+")[1].trim());
                    acc += x;
                } else {
                    String trim = str.split("-")[0].trim();
                    if (trim.isBlank()) {
                        trim = "-" + str.split("-")[1].trim();
                    }
                    long x = Long.parseLong(trim);
                    acc = x - acc;
                }
            }
            if (str.contains("<")) {
                long y = Long.parseLong(str.split("if")[1].split("<")[1].trim());
                if (acc < y) {
                    if (str.startsWith("acc")) {
                        long x = Long.parseLong(str.split("if")[0].split("\\+")[1].trim());
                        acc += x;
                    } else {
                        String trim = str.split("-")[0].trim();
                        if (trim.isBlank()) {
                            trim = "-" + str.split("-")[1].trim();
                        }
                        long x = Long.parseLong(trim);
                        acc = x - acc;
                    }
                }
            }

            if (str.contains(">")) {
                long y = Long.parseLong(str.split("if")[1].split(">")[1].trim());
                if (acc > y) {
                    if (str.startsWith("acc")) {
                        long x = Long.parseLong(str.split("if")[0].split("\\+")[1].trim());
                        acc += x;
                    } else {

                        String trim = str.split("-")[0].trim();
                        if (trim.isBlank()) {
                            trim = "-" + str.split("-")[1].trim();
                        }
                        long x = Long.parseLong(trim);
                        acc = x - acc;
                    }
                }
            }
        }
        System.out.println(acc);
        // 5477127
    }
}
