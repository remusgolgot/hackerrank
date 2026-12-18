package adventofcode.aoc2026.day7;

import java.util.HashSet;
import java.util.Set;

public class Main3
{

    public static void main(String[] args) {
        String s = "TFMH is at 11745,11008\n" +
                "WQ is at 12580,15825\n" +
                "PBTSD is at 12495,15891\n" +
                "QC is at 12495,15891\n" +
                "BMPFR is at 13013,15907\n" +
                "N is at 11604,10534\n" +
                "DCBD is at 12589,15458\n" +
                "GWNGF is at 13175,15537\n" +
                "SPP is at 12238,11524\n" +
                "FTTW is at 12342,16508\n" +
                "JR is at 12657,15012\n" +
                "BWMQ is at 12022,15979\n" +
                "KHPDQH is at 11576,16706\n" +
                "SQH is at 11653,10592\n" +
                "RKRHCH is at 11735,15959\n" +
                "VKBKRG is at 11632,15901\n" +
                "VMP is at 12847,16067\n" +
                "DTHRG is at 12496,10995\n" +
                "NHCS is at 12313,11449\n" +
                "VGS is at 13220,16159\n" +
                "SMS is at 11940,10867\n" +
                "KMQMG is at 12010,11377\n" +
                "KJKCN is at 12126,15775\n" +
                "C is at 11449,11003\n" +
                "HCKSSD is at 11165,15585\n" +
                "NCR is at 13176,15942\n" +
                "GRNK is at 12097,10759\n" +
                "TJNPRD is at 13139,16062\n" +
                "SSBJ is at 12194,11605\n" +
                "CGKNPB is at 12073,15442\n" +
                "CKM is at 12829,15861\n" +
                "RBPWWW is at 13044,15534\n" +
                "NFBCK is at 12702,16191\n" +
                "TRM is at 12371,15551\n" +
                "HP is at 12371,15551\n" +
                "PHH is at 12880,16302\n" +
                "FJFMPV is at 12737,15912\n" +
                "QGMNH is at 12466,16638\n" +
                "SDQHP is at 13230,16226\n" +
                "SDCGJD is at 12916,15343\n" +
                "SWRK is at 11969,15500\n" +
                "VTKB is at 13164,15850\n" +
                "QFN is at 12220,15455\n" +
                "BFMJ is at 11794,16499\n" +
                "BPT is at 12300,11425\n" +
                "GKQTP is at 12333,9973\n" +
                "BSMJG is at 12576,16481\n" +
                "GFWRDV is at 12106,10861\n" +
                "RCDQT is at 11370,10939\n" +
                "VFHN is at 10948,15566\n" +
                "QPBRPG is at 11956,10861\n" +
                "GNBB is at 12431,10980\n" +
                "NNJFHV is at 12427,14804\n" +
                "MTFQJ is at 11534,16520\n" +
                "PPFFCW is at 12701,15196\n" +
                "KDGKF is at 12200,10567\n" +
                "NFD is at 12068,10929\n" +
                "GD is at 12097,11211\n" +
                "MVH is at 11966,11543\n" +
                "MWBQB is at 12296,15686\n" +
                "B is at 11422,11625\n" +
                "FWKGRS is at 11931,16316\n" +
                "PTGJPQ is at 11886,10819\n" +
                "RP is at 11879,16426\n" +
                "PVF is at 12967,15904\n" +
                "MF is at 11645,11021\n" +
                "VMMR is at 11811,10834\n" +
                "NWGSN is at 12468,15942\n" +
                "HKMKPC is at 13222,15931\n" +
                "NDTCP is at 11872,15623\n" +
                "GNS is at 11867,15504\n" +
                "NQHJJR is at 12274,15186\n" +
                "W is at 11933,10754\n" +
                "Q is at 11201,10857\n" +
                "PKNT is at 12624,11186\n" +
                "HGQGT is at 11717,16572\n" +
                "SW is at 12201,11496\n" +
                "HDBT is at 12036,11273\n" +
                "TQPP is at 11820,16148\n" +
                "KBCVPK is at 11998,15953\n" +
                "DCGN is at 11814,10384\n" +
                "RK is at 12921,16863\n" +
                "DT is at 12318,11679\n" +
                "KP is at 10937,11049\n" +
                "BQBPW is at 12106,11453\n" +
                "FMW is at 12942,17223\n" +
                "BGKB is at 11868,11453\n" +
                "FFPGS is at 12298,10384\n" +
                "SMDQN is at 12496,15538\n" +
                "KMPT is at 12087,10426\n" +
                "BTCS is at 12658,16050\n" +
                "BWNM is at 11435,15399\n" +
                "QG is at 12924,16753\n" +
                "PN is at 12593,15822\n" +
                "WHHJ is at 11692,10160\n" +
                "HFWKDS is at 12560,14831\n" +
                "NCNSV is at 11930,15074\n" +
                "KC is at 12725,11641\n" +
                "DSGNS is at 12377,15648\n" +
                "RMNPN is at 11987,9779\n" +
                "NRJQCW is at 12135,15360\n" +
                "TCFW is at 12189,15878\n" +
                "TWVW is at 12396,15670\n" +
                "QFQC is at 12417,16215\n" +
                "SFS is at 12223,15300\n" +
                "MVQ is at 12707,16545\n" +
                "JQFWQB is at 12650,10700\n" +
                "FMB is at 12369,16581\n" +
                "VBKMG is at 12418,15755\n" +
                "QQRWBP is at 13230,15981\n" +
                "JKNR is at 12886,16596\n" +
                "DRVFFJ is at 12028,14910\n" +
                "TQPRR is at 12011,15722\n" +
                "GVBHH is at 11740,11101\n" +
                "GDDNV is at 11740,11773\n" +
                "TJWQW is at 12132,10534\n" +
                "FJNQC is at 12738,10594\n" +
                "CNMCTF is at 11730,15635\n" +
                "DRSHQM is at 11233,16033\n" +
                "TNKD is at 12182,10455\n" +
                "WMS is at 11940,15945\n" +
                "PW is at 12358,10869\n" +
                "PTNK is at 12472,16212\n" +
                "BRR is at 12392,10449\n" +
                "GQNF is at 12621,15702\n" +
                "NHHMT is at 13157,15979\n" +
                "DM is at 12115,15458\n" +
                "FJTKS is at 11853,10782\n" +
                "DSDJH is -25,+79 from HHFKF\n" +
                "HGGDVW is +42,+193 from GGV\n" +
                "JQ is +100,+62 from HSD\n" +
                "MDJMNM is -46,-20 from QBBG\n" +
                "VJNRD is -57,+202 from QBVW\n" +
                "CF is +169,-40 from QJJG\n" +
                "MKWWKJ is +15,+52 from CMR\n" +
                "RTGW is -293,-105 from QBHQ\n" +
                "DJCNGC is +110,+181 from VJHJ\n" +
                "TJCT is -232,+218 from NFFMJ\n" +
                "PFSNFC is -216,+179 from MRBRF\n" +
                "MWCDJ is -102,-59 from DGCSVC\n" +
                "JFGP is +198,+31 from BGS\n" +
                "SQ is +51,+151 from NMWH\n" +
                "BF is +36,+160 from KFWDD\n" +
                "HFSTWP is +125,+42 from PMCT\n" +
                "RV is -213,+19 from RWHMP\n" +
                "PGMKN is +205,+241 from PRSKNR\n" +
                "BFJV is -176,-47 from NTHKT\n" +
                "NWRFW is -69,-8 from RRBSNM\n" +
                "PNTGJ is -65,+300 from CHKTVD\n" +
                "TRPJ is -171,+48 from BQTN\n" +
                "BQJRV is -9,-122 from FDBKS\n" +
                "QPQF is +87,+14 from FSFP\n" +
                "S is +12,-25 from PRT\n" +
                "CSD is -16,-332 from HC\n" +
                "NWBWQ is -280,-56 from DPTWB\n" +
                "JHPSRF is +237,+24 from DCC\n" +
                "KQCWJ is +215,-295 from PKCJP\n" +
                "DGHD is +13,+230 from DVQHJN\n" +
                "HPNHG is -80,+131 from FH\n" +
                "BN is -22,+3 from MB\n" +
                "FNCR is -110,-181 from KKW\n" +
                "SVV is -51,-60 from PPQG\n" +
                "GDPSW is +27,-1 from RKNVP\n" +
                "GNM is +25,+142 from JTPP\n" +
                "GKKWJR is -60,+164 from GWMF\n" +
                "VFB is -114,-108 from QSKWNP\n" +
                "DC is -7,-33 from QPQT\n" +
                "SVGQC is -176,-47 from NTHKT\n" +
                "KWCP is +84,+121 from QN\n" +
                "BGWMJR is +92,+41 from QWBCN\n" +
                "NMW is +51,+151 from NMWH\n" +
                "TWBTTN is -15,-183 from PHVTJ\n" +
                "NCC is +195,-73 from PNTGJ\n" +
                "CNPGG is +51,-243 from WBM\n" +
                "HN is -83,-114 from GTRM\n" +
                "CTRDH is -96,+37 from VM\n" +
                "MDPGRP is +229,-164 from JMRJ\n" +
                "CDGFK is +44,-27 from QRFJR\n" +
                "NNCFJV is -66,+4 from VFHRJF\n" +
                "BBCCJ is +165,-96 from WRT\n" +
                "TWBTTN is -15,-183 from WHV\n" +
                "KJ is +205,+241 from PRSKNR\n" +
                "HBCBQ is +95,-114 from KKWKT\n" +
                "CSNPWW is +101,+11 from MM\n" +
                "FSWWF is -171,-38 from GFBSK\n" +
                "RTGW is -293,-105 from NRQDB\n" +
                "FN is -43,+276 from HCQNNW\n" +
                "TSVDF is +228,-144 from HDJHQB\n" +
                "DRDBG is +167,+121 from VB\n" +
                "GTCND is +86,-7 from VMSMD\n" +
                "QFD is +2,+173 from JPRPPF\n" +
                "DQWJ is -103,-214 from RVKB\n" +
                "SNKS is +257,+139 from NDBHR\n" +
                "PWC is -102,-97 from PT\n" +
                "PRDG is -27,-176 from DKNHRF\n" +
                "HCWGC is -205,+141 from JNTM\n" +
                "CFVSQ is +49,-432 from VJPJQ\n" +
                "NQB is -3,+52 from FVHF\n" +
                "CT is -57,+90 from GPKK\n" +
                "HWC is -244,-353 from WGM\n" +
                "MVC is -193,-27 from PPHVS\n" +
                "SD is -38,-133 from NDP\n" +
                "QR is -110,+11 from CQSF\n" +
                "NGCD is +139,-11 from KQR\n" +
                "KPQ is +130,-237 from SJNBNM\n" +
                "FM is +300,-254 from GDFH\n" +
                "VS is -124,+66 from FSGNFQ\n" +
                "TSQDF is +182,-157 from PDH\n" +
                "HVNWMM is -51,+243 from CHQ\n" +
                "WKST is -96,-124 from KJQM\n" +
                "SQTK is +101,+11 from MM\n" +
                "QFMR is +144,-165 from DRPWJP\n" +
                "JD is +384,+2 from BPPK\n" +
                "DCC is +167,+121 from VB\n" +
                "MM is -8,-215 from DST\n" +
                "GMC is +63,-337 from MNVGQG\n" +
                "DJCFCN is -119,+39 from CJJ\n" +
                "JDW is -122,-41 from CFVRNF\n" +
                "JPQMF is +102,+59 from VSFC\n" +
                "SCR is -84,-426 from QN\n" +
                "QP is -106,-138 from BCSKQN\n" +
                "DRDBG is +193,-218 from PWQH\n" +
                "QTGHFC is +69,+8 from BHVWG\n" +
                "GWMF is -7,+188 from K\n" +
                "FJSP is +57,-202 from TM\n" +
                "THJJMT is +178,-156 from RH\n" +
                "JRRHK is -63,+18 from QSKWNP\n" +
                "PPDDSG is -333,+198 from NM\n" +
                "QH is +74,+139 from GSQVVR\n" +
                "TNSH is -174,+48 from HK\n" +
                "PWC is -102,-97 from CMQC\n" +
                "JFGJM is +226,+153 from DMQR\n" +
                "JFQVQ is -46,+34 from KTTJH\n" +
                "CG is -143,-9 from HCGHBH\n" +
                "NPVWS is +11,+30 from FJNT\n" +
                "KVKKH is -83,-114 from GTRM\n" +
                "MPB is -276,+40 from T\n" +
                "SSN is +84,+10 from H\n" +
                "KN is +185,-67 from DWWJ\n" +
                "SQTK is +74,+139 from GSQVVR\n" +
                "MSMKM is +103,+214 from WQGPRF\n" +
                "PRDG is -27,-176 from PKRVD\n" +
                "K is -159,-99 from GCJSDT\n" +
                "THJJMT is +178,-156 from FMHV\n" +
                "GCJSDT is +167,-87 from SDJBW\n" +
                "GHHPQJ is -110,+11 from CQSF\n" +
                "KN is +185,-67 from WGBK\n" +
                "FSWWF is +62,+173 from DRFP\n" +
                "BP is +79,-268 from HJCDC\n" +
                "BCSKQN is +206,-3 from JDW\n" +
                "MQNGF is between SJV and NCK\n" +
                "RKNVP is +99,+233 from KJTJGH\n" +
                "JFGP is +198,+31 from MKWWKJ\n" +
                "V is -205,+224 from TSWS\n" +
                "TT is +157,+205 from WNTP\n" +
                "JBPKJR is +354,+157 from V\n" +
                "SRRTD is +246,+76 from RKD\n" +
                "QFMR is +144,-165 from VMR\n" +
                "DDB is -146,-290 from KCF\n" +
                "TC is -70,+44 from HTTM\n" +
                "MNVGQG is -94,-382 from JS\n" +
                "GHH is +186,+212 from TNTWGG\n" +
                "WWPRT is +199,-64 from MMVTV\n" +
                "HBR is -23,+235 from SPPBK\n" +
                "SP is -313,+349 from QNV\n" +
                "QBBG is -213,+229 from RTWPVR\n" +
                "GQP is +143,+163 from PTGJPQ\n" +
                "BSFM is -244,-163 from PCS\n" +
                "JD is +384,+2 from CWTT\n" +
                "HDHW is -12,-111 from NH\n" +
                "VFHRJF is -171,-38 from GFBSK\n" +
                "GPWQS is +181,-31 from WFGJN\n" +
                "SRVMHC is -116,+103 from VFR\n" +
                "CJG is +377,+23 from GFR\n" +
                "KVFFT is +146,+290 from TKVDB\n" +
                "KQTSCJ is -169,+192 from CJS\n" +
                "PWJGM is -19,-270 from SMDQN\n" +
                "WBTJGB is -273,+429 from FHG\n" +
                "CQVNWS is -141,-130 from RSMNJ\n" +
                "NR is -21,-11 from PT\n" +
                "MQGRSM is -9,-122 from FDBKS\n" +
                "MRSNTG is -66,+45 from NDBT\n" +
                "PCGGS is +69,+40 from WTVN\n" +
                "RWMN is +335,+201 from MJPBK\n" +
                "HQFKJF is -51,-60 from PPQG\n" +
                "CSNPWW is +186,+212 from TNTWGG\n" +
                "SPPBK is -11,+114 from CBG\n" +
                "FSDDW is +177,-47 from KDGKF\n" +
                "JSHPHQ is +23,-88 from CJG\n" +
                "DFH is -302,+99 from KQCWJ\n" +
                "BP is +79,-268 from KK\n" +
                "FW is -171,+48 from BQTN\n" +
                "DPTWB is +96,+174 from FGWM\n" +
                "FNS is between KSGC and NCC\n" +
                "SDQ is +300,-254 from GDFH\n" +
                "JH is -9,-136 from BQGJCM\n" +
                "GTCND is -11,+114 from CBG\n" +
                "NNPDQK is +12,+111 from NFKC\n" +
                "WJV is -182,+157 from FC\n" +
                "GQCTRC is +57,+44 from FFPGS\n" +
                "KMPCN is -225,+91 from HJCDC\n" +
                "MDPGRP is +215,+61 from R\n" +
                "HDJHQB is -103,+38 from RBWC\n" +
                "KVQDB is -76,-21 from HBR\n" +
                "DVDB is -197,+133 from FWKGRS\n" +
                "PWJGM is -19,-270 from BNFFD\n" +
                "PHH is +99,+233 from KJTJGH\n" +
                "RP is -25,+79 from HHFKF\n" +
                "NWBWQ is -280,-56 from DNVHFF\n" +
                "PNKHBC is -79,-167 from JR\n" +
                "QRFJR is -125,-236 from SMDKV\n" +
                "THQHQM is -84,-121 from QTHGQG\n" +
                "SVKFB is -124,+183 from BMCCM\n" +
                "FPSF is +69,+47 from GQCTRC\n" +
                "QBQSN is +13,+230 from DVQHJN\n" +
                "GGC is -2,-131 from CMQC\n" +
                "CT is +30,-45 from HWVDT\n" +
                "WDCMV is -245,+252 from GHJG\n" +
                "JGSBQV is +169,-40 from QJJG\n" +
                "CQFCPN is +75,-167 from BBNKST\n" +
                "TMTP is -232,-105 from SMS\n" +
                "DB is +267,-53 from GDGBGW\n" +
                "MFB is +375,+59 from RBRWK\n" +
                "BWSH is +46,-34 from JBQ\n" +
                "JKDW is -9,+18 from RW\n" +
                "TJCT is -232,+218 from WGBK\n" +
                "PR is +118,+58 from GRNK\n" +
                "THNGG is +167,+244 from TSVDF\n" +
                "HPS is +273,-429 from SWGFNP\n" +
                "JKCS is between FC and TSQDF\n" +
                "MDPGRP is +215,+61 from BGV\n" +
                "NMRDG is +124,-183 from BFMJQP\n" +
                "JSWCT is -104,+65 from NPVWS\n" +
                "HQ is -209,-21 from QCVKW\n" +
                "JMRWKH is -16,+142 from CKKFK\n" +
                "QGPS is +114,+108 from DGWSB\n" +
                "SGCKD is +116,-103 from CKKFK\n" +
                "BBQHR is +76,+26 from FJGTK\n" +
                "JHPSRF is +237,+24 from TC\n" +
                "DDCJVJ is +326,-129 from SF\n" +
                "GPWQS is -263,-5 from DRVFFJ\n" +
                "BM is +141,+130 from NGF\n" +
                "RVQF is -226,-153 from RWQWKR\n" +
                "SP is -313,+349 from PMF\n" +
                "DTWW is -99,-32 from JN\n" +
                "DWRJ is +405,-169 from QBQSN\n" +
                "VD is -257,-139 from QM\n" +
                "BGWMJR is +92,+41 from TSHB\n" +
                "WSPS is -36,-160 from FBTH\n" +
                "GPKK is -63,+107 from BRBNRJ\n" +
                "BP is +131,-198 from SWTV\n" +
                "WRT is -183,-144 from DVQVG\n" +
                "RBWC is +76,-81 from DB\n" +
                "GFS is +40,-132 from VMP\n" +
                "GW is -204,+9 from JFM\n" +
                "GNM is +25,+142 from PVHSW\n" +
                "NNJFHV is +24,+206 from TJP\n" +
                "TNPKMH is -136,-22 from FSWWF\n" +
                "PQJ is -147,+69 from DC\n" +
                "BG is +108,+164 from KB\n" +
                "DSDJH is -251,+139 from HQ\n" +
                "MFB is +375,+59 from QBHQ\n" +
                "PMVQF is +326,-129 from SF\n" +
                "JSHPHQ is +23,-88 from TGMVFG\n" +
                "QS is +197,-42 from CCQDS\n" +
                "BC is +162,-36 from WSQHJ\n" +
                "SFW is -11,-16 from RGGJ\n" +
                "DJB is +30,-45 from HWVDT\n" +
                "JDW is -9,-136 from BQGJCM\n" +
                "SWVV is +82,+148 from DTWW\n" +
                "HGGDVW is +42,+193 from WWVD\n" +
                "SPMQG is -224,-13 from TMTP\n" +
                "JDV is +75,-167 from BBNKST\n" +
                "RFNDS is +7,+134 from QG\n" +
                "DW is +3,-52 from SKSHKS\n" +
                "JSDNK is -133,-62 from PCS\n" +
                "KCP is -219,+54 from BGFBG\n" +
                "FQN is -18,+44 from GHJG\n" +
                "VBKMG is +192,+78 from DJB\n" +
                "NKHN is +169,-192 from NWK\n" +
                "WT is +26,+320 from RCPC\n" +
                "CGCBN is +124,-66 from SVFBVF\n" +
                "SHVRDD is -199,+64 from CGMN\n" +
                "JHPSRF is +86,+120 from HFPHV\n" +
                "RQRV is +9,-18 from PBBH\n" +
                "VMR is -148,-83 from VFFKMH\n" +
                "PHVTJ is +24,+206 from TJP\n" +
                "HNTVQN is -213,+19 from RWHMP\n" +
                "JN is -46,-28 from KMPT\n" +
                "WKJ is -157,-205 from SQP\n" +
                "RC is -244,-273 from HJ\n" +
                "KJK is +256,+215 from DTG\n" +
                "RVHM is -182,-246 from CC\n" +
                "M is -410,-122 from G\n" +
                "KNGQ is +333,-198 from TFVVG\n" +
                "CCDKM is +244,+353 from CBHMGW\n" +
                "MQGRSM is -119,+39 from CJJ\n" +
                "NR is +16,-241 from RNN\n" +
                "MMWMPK is +69,-275 from FTFJ\n" +
                "BGRSS is -257,+239 from HSJW\n" +
                "KHDR is -70,+44 from HTTM\n" +
                "KNR is -130,+237 from BB\n" +
                "FMQJVW is -99,-249 from FNS\n" +
                "BPPK is -158,+62 from MPTP\n" +
                "CNJPV is +21,+27 from SSN\n" +
                "QP is -106,-138 from BSPKS\n" +
                "JF is -65,-182 from BC\n" +
                "JKT is -94,+72 from GHHPQJ\n" +
                "RKD is -145,+183 from SQH\n" +
                "RWG is -205,-103 from GHH\n" +
                "QVWJ is -70,+142 from JDV\n" +
                "JSDNK is -133,-62 from JTJWH\n" +
                "HDQNG is +96,+174 from FGWM\n" +
                "SDDCHD is +38,+133 from DJJDS\n" +
                "NCSB is +43,-276 from CFD\n" +
                "KWBTF is -63,+337 from CBNM\n" +
                "TGSKBK is -49,+432 from HVPRQM\n" +
                "STBS is -93,+236 from JVS\n" +
                "QRFJR is -125,-236 from HDQNG\n" +
                "PVDRQ is -11,-30 from QPQF\n" +
                "WBJQQ is between NFKC and HDHW\n" +
                "QGMNH is between PMNW and BSMJG\n" +
                "QWBCN is between NGMKQ and WNNNWJ\n" +
                "RDTBNS is between WKJ and WNTP\n" +
                "RK is between FMW and TPFG\n" +
                "VJ is between QFD and BKHWSR\n" +
                "HHSHGH is between TNPKMH and JRT\n" +
                "QPQT is between QBHM and JQFWQB\n" +
                "JFGKMJ is between BRR and FPSF\n" +
                "KB is between FSGNFQ and CGCBN\n" +
                "PGP is between FJNQC and PKNT\n" +
                "RKRHCH is between VKBKRG and VMJD\n" +
                "GFK is between NGMKQ and WNNNWJ\n" +
                "DHQTK is between GFWRDV and HDBT\n" +
                "JTJWH is between HBGSH and WVBMR\n" +
                "NCTJG is between CKM and NHHMT\n" +
                "VGS is between QQRWBP and WB\n" +
                "QH is between DVQVG and KQ\n" +
                "HBCBQ is between QM and SNKS\n" +
                "KSGC is between F and KF\n" +
                "WBM is between JSG and TQGGDW\n" +
                "CW is between QHK and PGNMT\n" +
                "WWFNH is between SJNBNM and KNR\n" +
                "JQ is between KQKFR and GK\n" +
                "WT is between HQQMC and SMM\n" +
                "WKST is between GGV and RV\n" +
                "JNFMQS is between MSMKM and RVKB\n" +
                "JJMP is between JKFVC and KFWWG\n" +
                "PD is between RNN and SNK\n" +
                "HMHFR is between VFHN and QD\n" +
                "NDBTR is between VMJD and MW\n" +
                "JK is between DQNT and RWG\n" +
                "HRCHS is between BMPFR and JSDDC\n" +
                "TJFV is between DGWSB and VFB\n" +
                "KQR is between CHQ and CNPGG\n" +
                "CKBQH is between NNPDQK and NH\n" +
                "KFWWG is between JGQC and CRJTFN\n" +
                "SHHWW is between MTCC and VHTVK\n" +
                "PWDHNJ is between FNSVJR and FMGRJ\n" +
                "FMR is between JGQC and CRJTFN\n" +
                "HMHFR is between NK and QD\n" +
                "HP is between SDDCHD and NDP\n" +
                "DVJCTD is between PGNMT and QHK\n" +
                "TCFW is between BWMQ and FQVRQ\n" +
                "HKMKPC is between NCR and QBQSN\n" +
                "WDMWSK is between GRKRT and KJQM\n" +
                "CD is between DCGN and CSD\n" +
                "MVQ is between DVJCTD and CQFCPN\n" +
                "H is between VHSMKB and DK\n" +
                "NCTJG is between TNKNM and RDTBNS\n" +
                "BDJGW is between FMW and DGCSVC\n" +
                "NDBTR is between GSV and QCH\n" +
                "QW is between TT and NRDT\n" +
                "HCGHBH is between TQ and FMQJVW\n" +
                "BFJV is between JTFF and BRVJS\n" +
                "HFWKDS is between NCSB and HCQNNW\n" +
                "MRG is between HTVPG and BBSKQ\n" +
                "SKSHKS is between SFDPFG and SDDCHD\n" +
                "SNK is between QN and THQHQM\n" +
                "BKGKP is between KJK and MTMJJ\n" +
                "DWWJ is between NB and VKBRV\n" +
                "HSD is between PNW and KBHS\n" +
                "HCKSSD is between TRPJ and HCWGC\n" +
                "PQM is between SDCGJD and RKVVT\n" +
                "F is between MKMB and N\n" +
                "VQTKWH is between VQN and BRQGRW\n" +
                "MKMB is between JF and PQJ\n" +
                "HMRNCQ is between RGRW and JSSRBK\n" +
                "FK is between WMP and GSW\n" +
                "GSW is between CTRDH and CBMKBM\n" +
                "JFM is between J and SFW\n" +
                "KBCVPK is between BB and KPQ\n" +
                "FM is between GP and KJ\n" +
                "BKHB is between VSFC and MWCDJ\n" +
                "CHKTVD is between STBS and GN\n" +
                "HK is between WT and KK\n" +
                "JVS is between RMNPN and GKQTP\n" +
                "MQNGF is between KVQDB and SJV\n" +
                "HNTVQN is between GDCKKC and FTFJ\n" +
                "WSQHJ is between FSDDW and FJTKS\n" +
                "VHSMKB is between MF and GD\n" +
                "RGGJ is between NHCS and KC\n" +
                "GWNGF is between TNSBNF and WQCTDV\n" +
                "BBCCJ is between VFR and SGCKD\n" +
                "WRTQG is between DP and NKF\n" +
                "CTJDSH is between RVQF and DMQR\n" +
                "GP is between DJJDS and SD\n" +
                "RBRWK is between VHSR and CWTT\n" +
                "DVDB is between KKW and DJCNGC\n" +
                "GPJ is between TJWQW and WHHJ\n" +
                "WGD is between X and TDWW\n" +
                "WGD is between TDWW and RHD\n" +
                "RHD is between HR and CGCBFH\n" +
                "CMQ is between CTRDH and CBMKBM\n" +
                "R is between KKSTJ and VMSMD\n" +
                "NHKPC is between BJBNC and JSG\n" +
                "HW is between PPDDSG and TFVVG\n" +
                "NNCFJV is between HFSTWP and RVDFT\n" +
                "NFFMJ is between CTJDSH and NRQDB\n" +
                "TN is between SKFP and BKHB\n" +
                "TN is between DPQGF and SKFP\n" +
                "JMFGN is between QTGHFC and RRBSNM\n" +
                "NGCD is between DJCFCN and NQHJJR\n" +
                "HNK is between BFMJ and PFSNFC\n" +
                "DPQGF is between VHRTPB and HVHHC\n" +
                "PCN is between DPR and GW\n" +
                "JSQK is between FDNQ and CPV\n" +
                "VJ is between BKHWSR and NDBT\n" +
                "FNNBVM is between CJRDB and JTPP\n" +
                "TSWS is between P and JHFCT\n" +
                "PPFFCW is between JNSKV and DBW\n" +
                "WTVN is between TT and SQP\n" +
                "RJGBTH is between PKRVD and WP\n" +
                "HMRNCQ is between CGCBFH and HR\n" +
                "KJKCN is between GNS and MRSNTG\n" +
                "G is between BQBPW and MS\n" +
                "CF is between KCP and RKJ\n" +
                "JBN is between KCP and RKJ\n" +
                "SGPQ is between FNMGDH and TPFG\n" +
                "QG is between CCNBBS and GNCMT\n" +
                "FBJN is between BSPKS and RHSPRF\n" +
                "SDF is between MQJ and HHMK\n" +
                "FPDH is between TPF and PMT\n" +
                "MN is between MB and QNQPPT\n" +
                "HN is between FS and NRJQCW\n" +
                "PVQQS is between SB and PQS\n" +
                "GGC is between FN and CFD\n" +
                "NCK is between CCDKM and WGM\n" +
                "TGMVFG is between KWCP and QTHGQG\n" +
                "BN is between FJGTK and HGJFJ\n" +
                "SDCGJD is between BQJRV and RBPWWW\n" +
                "RVHM is between GBFBN and HHKBDP\n" +
                "GDCKKC is between RG and BJCMKJ\n" +
                "GKHHPV is between PMVQF and HCKSSD\n" +
                "TQPRR is between CGMN and WWPRT\n" +
                "HJ is between HVPRQM and CFVSQ\n" +
                "T is between BPT and GVBHH\n" +
                "SHHWW is between VHTVK and VTKB\n" +
                "FS is between NKHN and CJS\n" +
                "DRPWJP is between NWRFW and BHVWG\n" +
                "SVV is between JJDNQF and JKT\n" +
                "J is between GDDNV and BGKB\n" +
                "PVQQS is between HGJFJ and FJGTK\n" +
                "CNMCTF is between JFQVQ and JBQ\n" +
                "DKNHRF is between HVHHC and VHRTPB\n" +
                "PN is between RQRV and RW\n" +
                "BS is between CMR and WP\n" +
                "VHSR is between DGHD and SDWWS\n" +
                "FTNBFW is between MMRDHS and DJQCS\n" +
                "NKBDWR is between JWS and JBN\n" +
                "CVJ is between BWSH and KTTJH\n" +
                "JKNR is between SDF and WRF\n" +
                "QBDJNK is between QW and PRT\n" +
                "QNV is between TKVDB and DDB\n" +
                "MWBQB is between PMT and TPF\n" +
                "MHQS is between SDKC and SSVK\n" +
                "FMB is between PWQH and PMNW\n" +
                "BTVCJM is between PGNMT and FNCR\n" +
                "JMS is between WQGPRF and DQWJ\n" +
                "QJKQKP is between QBVW and FJSP\n" +
                "TS is between MTCC and BJ\n" +
                "JWS is between PGMSJN and CSKMM\n" +
                "NNNBJ is between SDQ and CN\n" +
                "WTJVCC is between KKWKT and JPRPPF\n" +
                "BGBQ is between SDKC and SSVK\n" +
                "SDQHP is between MVC and TJNPRD\n" +
                "SMDKV is between CMPNR and WDCMV\n" +
                "KKSTJ is between FDNQ and CPV\n" +
                "HQQMC is between CJG and TCTTW\n" +
                "KVH is between NRBSP and BGRSS\n" +
                "WWVD is between JMFGN and RHSPRF\n" +
                "CDDSVR is between SVKFB and BFMJQP\n" +
                "HGQGT is between KHPDQH and HVQV\n" +
                "SWRK is between PMF and DM\n" +
                "JNSF is between MNBHWW and SCSG\n" +
                "GFK is between KRTHT and QHGVW\n" +
                "BKGKP is between PBBH and JKDW\n" +
                "DQNT is between HWCTJF and BGV\n" +
                "TCM is between MQNGF and CCNBBS\n" +
                "NVBMM is between VJNRD and TM\n" +
                "VBMQV is between SDWWS and QNBVG\n" +
                "MS is between MVH and QHGJ\n" +
                "PQM is between CKKFK and SRVMHC\n" +
                "HQFKJF is between THNFJ and FFRTR\n" +
                "HC is between SKKW and SW\n" +
                "PCDH is between SQ and KMH\n" +
                "QBDJNK is between QW and QCVKW\n" +
                "GHHT is between DCBD and MTN\n" +
                "JHFCT is between SPMQG and THNGG\n" +
                "QFQC is between SKSHKS and NQB\n" +
                "RNK is between QPBRPG and NFD\n" +
                "VQTKWH is between PQM and VQN\n" +
                "WRTQG is between HHKBDP and GBFBN\n" +
                "SCSG is between PDH and WJV\n" +
                "HGR is between QCH and GSV\n" +
                "CPSH is between WR and NFH\n" +
                "JNSF is between NVBMM and MNBHWW\n" +
                "TNSH is between WBM and HVNWMM\n" +
                "PCDH is between CPSH and KMH\n" +
                "CTJ is between DTHRG and TVQTVG\n" +
                "WRF is between CCNBBS and GNCMT\n" +
                "CMQ is between NWGSN and TWVW\n" +
                "FW is between CDKVMP and NTGRPH\n" +
                "MN is between VMVF and QNQPPT\n" +
                "JMS is between MTFQJ and TQPP\n" +
                "CTSBFW is between DVQ and TWDHCT\n" +
                "MRG is between VJPJQ and TGSKBK\n" +
                "HRQGM is between SQP and FNMGDH\n" +
                "DK is between DHQTK and PR\n" +
                "WDMWSK is between GRKRT and BD\n" +
                "NK is between CDKVMP and NTGRPH\n" +
                "KGVV is between MMVTV and SHVRDD\n" +
                "D is between TNKD and RNK\n" +
                "KGVV is between NWK and KQTSCJ\n" +
                "QHGJ is between SSBJ and KMQMG\n" +
                "SKKW is between MPB and B\n" +
                "MJPBK is between SMM and PVHSW\n" +
                "FMR is between TNSBNF and WQCTDV\n" +
                "QPSS is between QSKWNP and QGPS\n" +
                "KHNV is between FNN and QC\n" +
                "SGPQ is between PQS and SB\n" +
                "VN is between JBPKJR and CD\n" +
                "MKFDG is between VS and SVFBVF\n" +
                "JH is between DRSHQM and BWNM\n" +
                "CKBQH is between VGCPKT and FP\n" +
                "FQVRQ is between PGMSJN and CSKMM\n" +
                "WPDB is between KHDR and VMR\n" +
                "QBHM is between VMMR and GQP\n" +
                "CTSBFW is between TWDHCT and HVQV\n" +
                "TSHB is between KVFFT and KCF\n" +
                "DPR is between CG and PCKVS\n" +
                "SSG is between VHHF and MHQS\n" +
                "RCWQ is between NRBSP and BGRSS\n" +
                "VBMQV is between FK and QNBVG\n" +
                "HNK is between WWFNH and JNFMQS\n" +
                "QS is between RGRW and JSSRBK\n" +
                "GBMG is between GHJG and FWFHN\n" +
                "JK is between BF and FBTH\n" +
                "TCTTW is between NFF and MKH\n" +
                "CMPNR is between PJC and WHS\n" +
                "PVF is between PWMP and SVFBVF\n" +
                "CN is between QF and BNFFD\n" +
                "CC is between KMPCN and KVKKH\n" +
                "GDGBGW is between KP and Q\n" +
                "JNVSWF is between PM and FBJN\n" +
                "HWCTJF is between MNVGQG and KWBTF\n" +
                "WHS is between RC and JNTM\n" +
                "WBJQQ is between QR and RVDFT\n" +
                "GBMG is between CGKNPB and FWFHN\n" +
                "KHNV is between RWQWKR and JFGJM\n" +
                "MPTP is between PMVQF and BSFM\n" +
                "FTNBFW is between MMRDHS and GJD\n" +
                "CCQDS is between DGCSVC and JPQMF\n" +
                "FQJRTR is between HW and CKCSGS\n" +
                "NFH is between MKH and NFF\n" +
                "NNTQTF is between JC and MW\n" +
                "JTPP is between SPP and SMDBNH\n" +
                "NNTQTF is between FMHV and JC\n" +
                "FNMGDH is between DDCJVJ and S\n" +
                "KHDR is between NGF and CQVNWS\n" +
                "PMCT is between HPNHG and NHKPC\n" +
                "GPWQS is between HPS and FHG\n" +
                "QBBG is between QHGVW and KRTHT\n" +
                "HRCHS is between JSDDC and RCJCCF\n" +
                "RWMN is between FJFMPV and PVF\n" +
                "VCS is between M and GKKWJR\n" +
                "QF is between QFN and WMS\n" +
                "JKCS is between VD and NDBHR\n" +
                "MMWMPK is between FNCR and VJHJ\n" +
                "BPK is between WFPG and JDV\n" +
                "QPSFK is between CNJPV and SWVV\n" +
                "NCNSV is between NKF and DP\n" +
                "NNNBJ is between VGCPKT and FP\n" +
                "DSGNS is between NMRDG and BMCCM\n" +
                "FQJRTR is between FMGRJ and FNSVJR\n" +
                "BRQGRW is between KJK and MTMJJ\n" +
                "QJKQKP is between WBTJGB and SWGFNP\n" +
                "WR is between WTJVCC and BRBNRJ\n" +
                "PBTSD is between HVPRQM and QBMT\n" +
                "RCWQ is between DW and FVHF\n" +
                "BPK is between WFPG and FTTW\n" +
                "P is between SRRTD and RCDQT\n" +
                "HHSHGH is between FPDH and JRT\n" +
                "JSQK is between GFS and GDPSW\n" +
                "JJDNQF is between FJNT and PVDRQ\n" +
                "CKCSGS is between WQ and PCGGS\n" +
                "TJFV is between PWDHNJ and PJC\n" +
                "RJGBTH is between GMC and CBNM\n" +
                "NMW is between FH and BGS\n" +
                "JGSBQV is between MQJ and HHMK\n" +
                "MKFDG is between NM and KNGQ\n" +
                "QPSS is between WSPS and KFWDD\n" +
                "PCKVS is between VCS and DT\n" +
                "RCJCCF is between NKBDWR and WMP\n" +
                "NDTCP is between MVGRDN and MGCDWN\n" +
                "JJMP is between JKFVC and BG\n" +
                "TS is between BJ and TNKNM\n" +
                "CW is between HWC and CBHMGW\n" +
                "PKCJP is between D and C\n" +
                "JSJW is between KR and BD\n" +
                "GN is between GPJ and PW\n" +
                "VFFKMH is between JSG and BJBNC\n" +
                "JNVSWF is between MDJMNM and PM\n" +
                "PD is between GQNF and SFS\n" +
                "CJ is between RH and SRKWG\n" +
                "SDJBW is between W and TFMH\n" +
                "FNN is between GK and KQKFR\n" +
                "GHHT is between MTN and SMDBNH\n" +
                "WHV is between NPVWS and QPQF\n" +
                "KVH is between CDDSVR and NWD\n" +
                "WB is between PBDDR and MVC\n" +
                "DVQ is between HTVPG and BBSKQ\n" +
                "TQ is between DFH and QPSFK\n" +
                "DNVHFF is between MVGRDN and MGCDWN\n" +
                "TVQTVG is between GNBB and PGP\n" +
                "KQ is between RSMNJ and BM\n" +
                "SSG is between VMVF and VHHF\n" +
                "GJD is between KBHS and PNW\n" +
                "TJNPRD is between NWPW and NMRDG\n" +
                "NFBCK is between BTCS and BGBQ\n" +
                "HGR is between BJCMKJ and RG\n" +
                "PTNK is between DJQCS and NWD\n" +
                "SVGQC is between HBGSH and WVBMR\n" +
                "KF is between CTJ and JFGKMJ\n" +
                "PBDDR is between JTFF and BRVJS\n" +
                "BS is between NB and VKBRV\n" +
                "PNKHBC is between THNFJ and FFRTR\n" +
                "CJ is between SRKWG and CVJ\n" +
                "PGMKN is between DBW and JNSKV\n" +
                "JSJW is between MRBRF and KR\n" +
                "HCKSSD is between FNNBVM and VHK";

        String[] ss = s.split("\n");

        Set<String> ats = new HashSet<>();

        for (String t : ss) {
            if (t.contains("is at")) {
                ats.add(t.split(" ")[0]);
            }
        }
        for (String t: ss) {
            if (t.contains("from")) {
                String x = t.split("from")[1].trim();
                String y = t.split(" ")[0];
                if (ats.contains(x) || ats.contains(y)) {
                    System.out.println(x);
                    System.out.println(y);
                    System.out.println(t);
                    System.out.println("here");
                }
            }
        }
    }

}
