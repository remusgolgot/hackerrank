package adventofcode.aoc2026.day11;

public class Main {

    public static void main(String[] args) {
        String s = "acc = acc + 517342153\n" +
                "acc = 93583607298017 - acc if acc > 46904038941465\n" +
                "acc = 21722499582624 - acc\n" +
                "acc = acc + 2770323254239 if acc > 34713763654616\n" +
                "acc = 24492822835554 - acc\n" +
                "acc = acc + -812\n" +
                "acc = 24492822833592 - acc if acc > 12159253583946\n" +
                "acc = acc + 2334269281098 if acc > -11597103614062\n" +
                "acc = acc + 247\n" +
                "acc = -9822960177897 - acc if acc < -4969402558968\n" +
                "acc = 9738045342986 - acc\n" +
                "acc = acc + 679367575701 if acc > 1712562726422\n" +
                "acc = 10417412917491 - acc\n" +
                "acc = acc + -1581384355924 if acc < -4728636144261\n" +
                "acc = 9864061722337 - acc if acc > 4893306277804\n" +
                "acc = -474967616811 - acc\n" +
                "acc = acc + 341264305469 if acc > 2591871859565\n" +
                "acc = acc + -110\n" +
                "acc = acc + 990469706300 if acc > 3531417676748\n" +
                "acc = acc + -811\n" +
                "acc = 856766392567 - acc if acc > 442117134330\n" +
                "acc = -4908698703273 - acc\n" +
                "acc = acc + 2841789804346 if acc < -2456392129785\n" +
                "acc = acc + 288275891418 if acc > -1514471483498\n" +
                "acc = acc + 820\n" +
                "acc = -1778633005658 - acc if acc < -893679972586\n" +
                "acc = acc + 123571569725 if acc > -726549865459\n" +
                "acc = -86690602315 - acc if acc < -40856878194\n" +
                "acc = 748608604126 - acc if acc > 373054010141\n" +
                "acc = acc + -39335723443 if acc < 244512335694\n" +
                "acc = 295738165996 - acc\n" +
                "acc = acc + -11495825293 if acc < 184248847175\n" +
                "acc = 284242340980 - acc if acc > 142394994825\n" +
                "acc = acc + 501\n" +
                "acc = 53470013409 - acc if acc > 26432460325\n" +
                "acc = acc + 7103995494 if acc > 20508876018\n" +
                "acc = -54487498278 - acc if acc < -27417831940\n" +
                "acc = 6231020487 - acc\n" +
                "acc = acc + 2306118047 if acc > -17332226725\n" +
                "acc = acc + -197\n" +
                "acc = 8537138661 - acc\n" +
                "acc = acc + 2746429546 if acc > 27610069158\n" +
                "acc = acc + -32428030205 if acc > 5593635441\n" +
                "acc = -21144461749 - acc\n" +
                "acc = -21144462046 - acc if acc < -10530692225\n" +
                "acc = acc + -669\n" +
                "acc = -4932023706 - acc if acc < -2487939401\n" +
                "acc = acc + 816309284 if acc > -448243546\n" +
                "acc = acc + -226799871 if acc < -2027185581\n" +
                "acc = 3668487132 - acc\n" +
                "acc = acc + -4485422330 if acc > 1833854256\n" +
                "acc = acc + -316428728 if acc < 643258132\n" +
                "acc = -1133363103 - acc if acc < -578456564\n" +
                "acc = 1295626099 - acc\n" +
                "acc = acc + -1181669066 if acc > 649461650\n" +
                "acc = acc + -9031327 if acc < 376546700\n" +
                "acc = acc + -136\n" +
                "acc = acc + 95784926 if acc > -507035033\n" +
                "acc = acc + -23058684 if acc < 141708757\n" +
                "acc = acc + -650768925 if acc > 90042469\n" +
                "acc = -473116541 - acc if acc < -236558270\n" +
                "acc = acc + -214\n" +
                "acc = acc + 24953441 if acc > -90114632\n" +
                "acc = acc + -27563736 if acc < -218831983\n" +
                "acc = acc + 745\n" +
                "acc = -148870579 - acc if acc < -74435289\n" +
                "acc = acc + 18310832 if acc > 61039160\n" +
                "acc = acc + -103143141 if acc > 29564990\n" +
                "acc = -44017518 - acc\n" +
                "acc = acc + 2567410 if acc > 1520684\n" +
                "acc = -41451078 - acc\n" +
                "acc = acc + -9025625 if acc < -52204020\n" +
                "acc = acc + 57941124 if acc < -25372215\n" +
                "acc = acc + 29226976 if acc < 3707041\n" +
                "acc = acc + 142\n" +
                "acc = acc + 790132 if acc > 24198941\n" +
                "acc = 37481659 - acc if acc > 18740829\n" +
                "acc = acc + -1443835 if acc < 13657249\n" +
                "acc = 21004026 - acc\n" +
                "acc = acc + -1429023 if acc < 4190879\n" +
                "acc = acc + 999\n" +
                "acc = 19577675 - acc if acc > 9788837\n" +
                "acc = acc + -648961 if acc < 6559234\n" +
                "acc = 9974681 - acc\n" +
                "acc = 9974313 - acc if acc > 4987156\n" +
                "acc = acc + 185662 if acc > 914582\n" +
                "acc = acc + -224384 if acc < 3734600\n" +
                "acc = acc + 333772 if acc > 279663\n" +
                "acc = 5468377 - acc\n" +
                "acc = acc + 245353 if acc > 124004\n" +
                "acc = 5714057 - acc if acc > 2857028\n" +
                "acc = acc + -840\n" +
                "acc = 2817135 - acc if acc > 1408567\n" +
                "acc = acc + -718611 if acc > 686668\n" +
                "acc = 650903 - acc if acc > 325451\n" +
                "acc = acc + -24035 if acc < 88467\n" +
                "acc = 262363 - acc if acc > 131181\n" +
                "acc = acc + 82\n" +
                "acc = acc + 10867 if acc > -63007\n" +
                "acc = 85979 - acc\n" +
                "acc = acc + -700\n" +
                "acc = acc + -6153 if acc < 80046\n" +
                "acc = acc + -101396 if acc > 38785\n" +
                "acc = acc + 6130 if acc > 25052\n" +
                "acc = -17198 - acc\n" +
                "acc = acc + -10709 if acc < -1845\n" +
                "acc = acc + 10760 if acc > 45806\n" +
                "acc = acc + -4435 if acc < 56025\n" +
                "acc = acc + 65221 if acc < -12400\n" +
                "acc = 40271 - acc if acc > 20135\n" +
                "acc = acc + 410\n" +
                "acc = 7367 - acc\n" +
                "acc = acc + -13\n" +
                "acc = acc + -16384 if acc > 3192\n" +
                "acc = -10806 - acc\n" +
                "acc = acc + -870\n" +
                "acc = -13353 - acc if acc < -6676\n" +
                "acc = -4413 - acc\n" +
                "acc = acc + 864\n" +
                "acc = -2544 - acc\n" +
                "acc = acc + 4096 if acc < -1575\n" +
                "acc = acc + 2048 if acc < 473\n" +
                "acc = acc + 1024 if acc < 1497\n" +
                "acc = acc + -82\n" +
                "acc = 4790 - acc\n" +
                "acc = acc + -757\n" +
                "acc = acc + -512 if acc > 2106\n" +
                "acc = 3771 - acc\n" +
                "acc = acc + 256 if acc < 1921\n" +
                "acc = acc + 938\n" +
                "acc = 5005 - acc\n" +
                "acc = acc + 656\n" +
                "acc = 5996 - acc\n" +
                "acc = acc + 128 if acc < 3322\n" +
                "acc = acc + -64 if acc > 3385\n" +
                "acc = acc + -10\n" +
                "acc = 5814 - acc\n" +
                "acc = acc + -32 if acc > 2470\n" +
                "acc = acc + -866\n" +
                "acc = 2179 - acc\n" +
                "acc = acc + 117\n" +
                "acc = 1415 - acc if acc > 707\n" +
                "acc = 1959 - acc\n" +
                "acc = acc + 843\n" +
                "acc = 4205 - acc if acc < 2103\n" +
                "acc = 3639 - acc\n" +
                "acc = acc + 984\n" +
                "acc = 4279 - acc\n" +
                "acc = acc + -78\n" +
                "acc = 3369 - acc if acc < 1685\n" +
                "acc = 3522 - acc\n" +
                "acc = acc + -922\n" +
                "acc = 1444 - acc\n" +
                "acc = acc + 387\n" +
                "acc = 1258 - acc\n" +
                "acc = 681 - acc if acc > 340\n" +
                "acc = acc + -263\n" +
                "acc = 622 - acc\n" +
                "acc = acc + -1 if acc > 545\n" +
                "acc = acc + 470\n" +
                "acc = 1881 - acc\n" +
                "acc = acc + 780\n" +
                "acc = 3672 - acc";

        String[] ss = s.split("\n");

        long acc = 2026;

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
