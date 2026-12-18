package adventofcode.aoc2026.day2;

/**
 * https://adventofcode.com/2026/day/2
 */
public class Main {

    public static void main(String[] args) {

        // 3511

        String source = "roygbv";
        String t1 = "vbgyor";
        String t2 = "vvvvvv";
        String t3 = "roygbv";
        String t4 = "obbvb";
        String s = "orbvbrvbovbrbvrbbvgbrroogroogbvrgrvgvbvobboovbobbogbgrrvrgrvbogvgbgvbobvrobrvggbrvvbovbvbvvrvovvgrvrgrgoovvgrogbvogvgbbvovgggrvgvgggogovvgoorvgovvvvgrvbgggorbgogbovovvggvgorvvvorbrbrrbbgogggboroggrrgbvrrrbovvrvggvbovgrrrvvovgoovvobovggrrvbvobbvrvggvbovbvgogbrrorogrbrvvgrvgoborbbroogogovvovvoogovbrrovvbobrvgvooovgvvobrovgvgvvbvgvbrbvvbrorvogbbrrgbbbgrbbgvggobrvbbboggororvvgbobvvoogbrgrogrrrvorvgborvbobvvrbbbrgbbrbvbvgbvvvggorvgrvrbgorogrvvrbvvogbobggvgvgrvggoogggvgvvrvbgvvgbvovvrbbrvggbbvvgbgbgoorgobbvbobrorvobvovvvrrgovrgvvbgggrrrggbgrgrrggvorvgvovobrgbvgrgggbvvogbgoovbgbgrbgvgrvbvrvvovvrvoborovvrrbvvgobbrborvogrvbbrgbrbrbrbbbgbbovvrbvgvvobgboogrrgvogrvoorvobgroovrrgrobvvgovbvovggrovovgvvbggrvrrgvgbbrvrbvrogbrgbvoovvbovovbrvrrororvvbbvrvbgvvgobbgvovvbvbogvvrrrvbbvvgvbrgborgrvrboovvgbvbrvbrvorrrorrrvvobovbobobrbbbgbgvgggbrgvrrvggrogvbgvbrrvbrbobrrvrgogooggovovvrrrobvgrgooggvgogrrooovgrovgvrbgvogovgvogorobogvgrrogbgvgovbvbbvbgbbvvgoovvvgrgvgbvoborrorvbbvbvgbvvogboogogvobgggroogro";
        // 16

        // 6* folds + posoflastc -1

        int folds = 0;

        // if next char is contained in remaining source, do not increment folds

        Result result1 = getResult(t1, folds, source);
        Result result2 = getResult(t2, folds, source);
        Result result3 = getResult(t3, folds, source);
        Result result4 = getResult(t4, folds, source);
        Result result = getResult(s, folds, source);

        System.out.println(result1.folds());
        System.out.println(result1.folds() * 6 + source.indexOf(result1.c()));

        System.out.println(result2.folds());
        System.out.println(result2.folds() * 6 + source.indexOf(result2.c()));

        System.out.println(result3.folds());
        System.out.println(result3.folds() * 6 + source.indexOf(result3.c()));

        System.out.println(result4.folds());
        System.out.println(result4.folds() * 6 + source.indexOf(result4.c()));

        System.out.println(result.folds());
        System.out.println(result.folds() * 6 + source.indexOf(result.c()));
    }

    private static Result getResult(String s, int folds, String source) {
        int i = 1;
        int j = 0;
        char c = 'A';
        while (j < s.length()) {
            c = s.charAt(j);
            if (i == 6) {
                folds++;
                i = 0;
            } else {
                if (source.substring(i).indexOf(c) == -1) {
                    folds++;
                    i = 0;
                } else {
                    i = source.indexOf(c) + 1;
                    j++;
                }
            }
        }

//        if (c == 'r') {
//            folds++;
//        }
        Result result = new Result(folds, c);
        return result;
    }

    private record Result(int folds, char c) {
    }
}
