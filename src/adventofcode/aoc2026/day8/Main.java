package adventofcode.aoc2026.day8;

public class Main {
    public static void main(String[] args) {
        //Seed: abcde
        //Password start: 60
        //Password length: 8

        //Seed: mvgwqphb
        //Password start: 1350
        //Password length: 16

        String seed = "mvgwqphb";
        StringBuilder currentWord = new StringBuilder(seed);
        int start = 1350;
        int length = 16;
        int i = 0;
        while (currentWord.length() < start + length) {
            String substring = currentWord.substring(i, i + i + 1);
            currentWord.append(new StringBuilder(substring).reverse());
            i++;
//            System.out.println(currentWord);
        }
        System.out.println(currentWord.substring(start - 1, start - 1 + length));
    }
}
