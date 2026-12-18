package adventofcode.aoc2026.day2;

/**
 * https://adventofcode.com/2026/day/2
 */
public class Main2 {

    public static void main(String[] args) {

        // 3511

        String source = "roygbv";
        String s = "orbvbrvbovbrbvrbbvgbrroogroogbvrgrvgvbvobboovbobbogbgrrvrgrvbogvgbgvbobvrobrvggbrvvbovbvbvvrvovvgrvrgrgoovvgrogbvogvgbbvovgggrvgvgggogovvgoorvgovvvvgrvbgggorbgogbovovvggvgorvvvorbrbrrbbgogggboroggrrgbvrrrbovvrvggvbovgrrrvvovgoovvobovggrrvbvobbvrvggvbovbvgogbrrorogrbrvvgrvgoborbbroogogovvovvoogovbrrovvbobrvgvooovgvvobrovgvgvvbvgvbrbvvbrorvogbbrrgbbbgrbbgvggobrvbbboggororvvgbobvvoogbrgrogrrrvorvgborvbobvvrbbbrgbbrbvbvgbvvvggorvgrvrbgorogrvvrbvvogbobggvgvgrvggoogggvgvvrvbgvvgbvovvrbbrvggbbvvgbgbgoorgobbvbobrorvobvovvvrrgovrgvvbgggrrrggbgrgrrggvorvgvovobrgbvgrgggbvvogbgoovbgbgrbgvgrvbvrvvovvrvoborovvrrbvvgobbrborvogrvbbrgbrbrbrbbbgbbovvrbvgvvobgboogrrgvogrvoorvobgroovrrgrobvvgovbvovggrovovgvvbggrvrrgvgbbrvrbvrogbrgbvoovvbovovbrvrrororvvbbvrvbgvvgobbgvovvbvbogvvrrrvbbvvgvbrgborgrvrboovvgbvbrvbrvorrrorrrvvobovbobobrbbbgbgvgggbrgvrrvggrogvbgvbrrvbrbobrrvrgogooggovovvrrrobvgrgooggvgogrrooovgrovgvrbgvogovgvogorobogvgrrogbgvgovbvbbvbgbbvvgoovvvgrgvgbvoborrorvbbvbvgbvvogboogogvobgggroogro";

        // r,v,b,g,y,o

        // vrvbvg => 6 + 5 + 6*2 + 5 + 5 => 33

        // groovyyoyo => rvgyyyoooo => 6 + 5 + 4 + 5 + 12 + 5 + 18

        int cr = 0;
        int co = 0;
        int cy = 0;
        int cg = 0;
        int cb = 0;
        int cv = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == 'r') {
                cr++;
            }
            if (s.charAt(i) == 'o') {
                co++;
            }
            if (s.charAt(i) == 'y') {
                cy++;
            }
            if (s.charAt(i) == 'g') {
                cg++;
            }
            if (s.charAt(i) == 'b') {
                cb++;
            }
            if (s.charAt(i) == 'v') {
                cv++;
            }
        }
        // rvbgyo
        // trap!!! there is no y in the input
        int total = 6*cr + 5 + 6*(cv-1) + 5 + 6*(cb-1) + 5 + 6*(cg-1) + 4 +6*(co-1);
        System.out.println(total);
    }

}
