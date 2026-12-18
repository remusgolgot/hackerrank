package adventofcode.aoc2026.day7;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * https://adventofcode.com/2026/day/7
 */
public class Main2 {

    static class Point {
        int x;
        int y;

        public Point(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    public static void main(String[] args) {
        String input =
                "A is at 10606,13707\n" +
                        "B is +17,-161 from A\n" +
                        "C is -91,+60 from D\n" +
                        "E is at 10379,13888\n" +
                        "G is +0,-0 from H\n" +
                        "SHOVEL is between F and C\n" +
                        "F is at 9960,13817\n" +
                        "D is between E and B";

        String input1 = "TWVW is at 12396,15670\n" +
                "CMQ is between NWGSN and TWVW\n" +
                "NWGSN is at 12468,15942\n" +
                "TS is between MTCC and BJ\n" +
                "JWS is between PGMSJN and CSKMM\n" +
                "FMB is at 12369,16581\n" +
                "NNNBJ is between SDQ and CN\n" +
                "MTDT is between FVV and BT\n" +
                "JQ is +100,+62 from HSD\n" +
                "MDJMNM is -46,-20 from QBBG\n" +
                "WTJVCC is between KKWKT and JPRPPF\n" +
                "VJNRD is -57,+202 from QBVW\n" +
                "PCDH is between SQ and KMH\n" +
                "VBKMG is at 12418,15755\n" +
                "QBDJNK is between QW and QCVKW\n" +
                "GHHT is between DCBD and MTN\n" +
                "CF is +169,-40 from QJJG\n" +
                "QQRWBP is at 13230,15981\n" +
                "QFQC is between SKSHKS and NQB\n" +
                "JFGP is +198,+31 from BGS\n" +
                "VQTKWH is between PQM and VQN\n" +
                "SQ is +51,+151 from NMWH\n" +
                "WRTQG is between HHKBDP and GBFBN\n" +
                "BF is +36,+160 from KFWDD\n" +
                "JBN is between KCP and RKJ\n" +
                "JKNR is at 12886,16596\n" +
                "SCSG is between PDH and WJV\n" +
                "NRJQCW is at 12135,15360\n" +
                "HGR is between QCH and GSV\n" +
                "TCFW is at 12189,15878\n" +
                "CPSH is between WR and NFH\n" +
                "SM is -9,+241 from HFSTWP\n" +
                "RV is -213,+19 from RWHMP\n" +
                "JNSF is between NVBMM and MNBHWW\n" +
                "TNSH is between WBM and HVNWMM\n" +
                "PGMKN is +205,+241 from PRSKNR\n" +
                "PCDH is between CPSH and KMH\n" +
                "KHNV is between FNN and QC\n" +
                "BFJV is -176,-47 from NTHKT\n" +
                "NWRFW is -69,-8 from RRBSNM\n" +
                "TRPJ is -171,+48 from BQTN\n" +
                "SGPQ is between PQS and SB\n" +
                "MKFDG is between VS and SVFBVF\n" +
                "JH is between DRSHQM and BWNM\n" +
                "DRVFFJ is at 12028,14910\n" +
                "TQPRR is at 12011,15722\n" +
                "KPD is at 12682,15709\n" +
                "MKWWKJ is +15,+52 from CMR\n" +
                "NHHMT is at 13157,15979\n" +
                "VSQ is -133,-162 from WQ\n" +
                "CMPNR is between PJC and WHS\n" +
                "RTGW is -293,-105 from QBHQ\n" +
                "CN is between QF and BNFFD\n" +
                "DJCNGC is +110,+181 from VJHJ\n" +
                "TJCT is -232,+218 from NFFMJ\n" +
                "PFSNFC is -216,+179 from MRBRF\n" +
                "DSGNS is at 12377,15648\n" +
                "MWCDJ is -102,-59 from DGCSVC\n" +
                "CC is between KMPCN and KVKKH\n" +
                "JNVSWF is between PM and FBJN\n" +
                "HWCTJF is between MNVGQG and KWBTF\n" +
                "BQJRV is -9,-122 from FDBKS\n" +
                "WRF is between CCNBBS and GNCMT\n" +
                "S is +12,-25 from PRT\n" +
                "FW is between CDKVMP and NTGRPH\n" +
                "NWBWQ is -280,-56 from DPTWB\n" +
                "DSDJH is -25,+79 from HHFKF\n" +
                "JHPSRF is +237,+24 from DCC\n" +
                "MN is between VMVF and QNQPPT\n" +
                "DGHD is +13,+230 from DVQHJN\n" +
                "HPNHG is -80,+131 from FH\n" +
                "SM is -9,+241 from JBQD\n" +
                "BN is -22,+3 from MB\n" +
                "FNCR is -110,-181 from KKW\n" +
                "SVV is -51,-60 from PPQG\n" +
                "GDPSW is +27,-1 from RKNVP\n" +
                "GNM is +25,+142 from JTPP\n" +
                "JMS is between MTFQJ and TQPP\n" +
                "VFB is -114,-108 from QSKWNP\n" +
                "CTSBFW is between DVQ and TWDHCT\n" +
                "SVGQC is -176,-47 from NTHKT\n" +
                "NGWG is at 13128,15803\n" +
                "MRG is between VJPJQ and TGSKBK\n" +
                "PBTSD is at 12495,15891\n" +
                "KTDF is +186,+65 from JKWRJK\n" +
                "RQ is +57,-52 from FVQDBB\n" +
                "KWCP is +84,+121 from QN\n" +
                "WDMWSK is between GRKRT and BD\n" +
                "RQ is at 12532,15510\n" +
                "SPP is -222,-128 from HNKR\n" +
                "NK is between CDKVMP and NTGRPH\n" +
                "BGWMJR is +92,+41 from QWBCN\n" +
                "HFWKDS is at 12560,14831\n" +
                "NCNSV is at 11930,15074\n" +
                "KGVV is between MMVTV and SHVRDD\n" +
                "KGVV is between NWK and KQTSCJ\n" +
                "MJPBK is between SMM and PVHSW\n" +
                "NMW is +51,+151 from NMWH\n" +
                "FMR is between TNSBNF and WQCTDV\n" +
                "QPSS is between QSKWNP and QGPS\n" +
                "TWBTTN is -15,-183 from PHVTJ\n" +
                "MDR is -84,-73 from FTTW\n" +
                "HN is -83,-114 from GTRM\n" +
                "RKRHCH is between VKBKRG and VMJD\n" +
                "GFK is between NGMKQ and WNNNWJ\n" +
                "HRCHS is between BMPFR and JSDDC\n" +
                "QFQC is at 12417,16215\n" +
                "SFS is at 12223,15300\n" +
                "CNPGG is +51,-243 from WBM\n" +
                "TJFV is between DGWSB and VFB\n" +
                "KQR is between CHQ and CNPGG\n" +
                "CKBQH is between NNPDQK and NH\n" +
                "KFWWG is between JGQC and CRJTFN\n" +
                "SHHWW is between MTCC and VHTVK\n" +
                "PWDHNJ is between FNSVJR and FMGRJ\n" +
                "BBCCJ is +165,-96 from WRT\n" +
                "FMR is between JGQC and CRJTFN\n" +
                "HMHFR is between NK and QD\n" +
                "HP is between SDDCHD and NDP\n" +
                "NNCFJV is -66,+4 from VFHRJF\n" +
                "MVQ is at 12707,16545\n" +
                "DVJCTD is between PGNMT and QHK\n" +
                "TCFW is between BWMQ and FQVRQ\n" +
                "HKMKPC is between NCR and QBQSN\n" +
                "HCKSSD is between TRPJ and HCWGC\n" +
                "TWBTTN is -15,-183 from WHV\n" +
                "WHS is between RC and JNTM\n" +
                "WBJQQ is between QR and RVDFT\n" +
                "KJ is +205,+241 from PRSKNR\n" +
                "GBMG is between CGKNPB and FWFHN\n" +
                "KHNV is between RWQWKR and JFGJM\n" +
                "MPTP is between PMVQF and BSFM\n" +
                "HBCBQ is +95,-114 from KKWKT\n" +
                "CSNPWW is +101,+11 from MM\n" +
                "FTNBFW is between MMRDHS and GJD\n" +
                "CCQDS is between DGCSVC and JPQMF\n" +
                "VGS is at 13220,16159\n" +
                "FQJRTR is between HW and CKCSGS\n" +
                "NFH is between MKH and NFF\n" +
                "FSWWF is -171,-38 from GFBSK\n" +
                "RTGW is -293,-105 from NRQDB\n" +
                "NNTQTF is between JC and MW\n" +
                "FN is -43,+276 from HCQNNW\n" +
                "DRDBG is +167,+121 from VB\n" +
                "JTPP is between SPP and SMDBNH\n" +
                "GTCND is +86,-7 from VMSMD\n" +
                "CJ is between SRKWG and CVJ\n" +
                "KJQM is +71,+30 from WG\n" +
                "QFD is +2,+173 from JPRPPF\n" +
                "PGMKN is between DBW and JNSKV\n" +
                "JSJW is between MRBRF and KR\n" +
                "FT is between FNNBVM and VHK\n" +
                "DQWJ is -103,-214 from RVKB\n" +
                "SNKS is +257,+139 from NDBHR\n" +
                "TN is between DPQGF and SKFP\n" +
                "PWC is -102,-97 from PT\n" +
                "PRDG is -27,-176 from DKNHRF\n" +
                "NNTQTF is between FMHV and JC\n" +
                "FNMGDH is between DDCJVJ and S\n" +
                "HCWGC is -205,+141 from JNTM\n" +
                "KHDR is between NGF and CQVNWS\n" +
                "PMCT is between HPNHG and NHKPC\n" +
                "GPWQS is between HPS and FHG\n" +
                "CFVSQ is +49,-432 from VJPJQ\n" +
                "NQB is -3,+52 from FVHF\n" +
                "HWC is -244,-353 from WGM\n" +
                "QBBG is between QHGVW and KRTHT\n" +
                "CT is -57,+90 from GPKK\n" +
                "HRCHS is between JSDDC and RCJCCF\n" +
                "RWMN is between FJFMPV and PVF\n" +
                "SD is -38,-133 from NDP\n" +
                "QF is between QFN and WMS\n" +
                "JKCS is between VD and NDBHR\n" +
                "QR is -110,+11 from CQSF\n" +
                "TSQDF is +182,-157 from PDH\n" +
                "MMWMPK is between FNCR and VJHJ\n" +
                "HVNWMM is -51,+243 from CHQ\n" +
                "BPK is between WFPG and JDV\n" +
                "WKST is -96,-124 from MDTJ\n" +
                "NCNSV is between NKF and DP\n" +
                "DM is at 12115,15458\n" +
                "SQTK is +101,+11 from MM\n" +
                "QFMR is +144,-165 from DRPWJP\n" +
                "BWNM is +114,+124 from FJ\n" +
                "JSQK is between FDNQ and CPV\n" +
                "VJ is between BKHWSR and NDBT\n" +
                "JKWRJK is -79,-167 from JR\n" +
                "JD is +384,+2 from BPPK\n" +
                "PPFFCW is between JNSKV and DBW\n" +
                "FPDH is +109,-57 from HNKN\n" +
                "DCC is +167,+121 from VB\n" +
                "WTVN is between TT and SQP\n" +
                "RJGBTH is between PKRVD and WP\n" +
                "GMC is +63,-337 from MNVGQG\n" +
                "HMRNCQ is between CGCBFH and HR\n" +
                "DJCFCN is -119,+39 from CJJ\n" +
                "JPQMF is +102,+59 from VSFC\n" +
                "WDMWSK is between GRKRT and KJQM\n" +
                "QP is -106,-138 from BCSKQN\n" +
                "DRDBG is +193,-218 from PWQH\n" +
                "QTGHFC is +69,+8 from BHVWG\n" +
                "THJJMT is +178,-156 from RH\n" +
                "CNMCTF is at 11730,15635\n" +
                "MVQ is between DVJCTD and CQFCPN\n" +
                "FJSP is +57,-202 from TM\n" +
                "NCTJG is between TNKNM and RDTBNS\n" +
                "NDBTR is between GSV and QCH\n" +
                "PPDDSG is -333,+198 from NM\n" +
                "BFJV is between JTFF and BRVJS\n" +
                "NGCD is +139,-11 from KQR\n" +
                "KPQ is +130,-237 from SJNBNM\n" +
                "MDR is at 12426,16581\n" +
                "HFWKDS is between NCSB and HCQNNW\n" +
                "RDJF is -197,+133 from FWKGRS\n" +
                "SDCGJD is at 12916,15343\n" +
                "SWRK is at 11969,15500\n" +
                "MRG is between HTVPG and BBSKQ\n" +
                "SNK is between QN and THQHQM\n" +
                "FM is +300,-254 from GDFH\n" +
                "VS is -124,+66 from FSGNFQ\n" +
                "BKGKP is between KJK and MTMJJ\n" +
                "DWWJ is between NB and VKBRV\n" +
                "HNKR is at 12671,16150\n" +
                "HSD is between PNW and KBHS\n" +
                "QH is +74,+139 from GSQVVR\n" +
                "TNSH is -174,+48 from HK\n" +
                "PWC is -102,-97 from CMQC\n" +
                "BGBQ is between SDKC and SSVK\n" +
                "SDQHP is between MVC and TJNPRD\n" +
                "SMDKV is between CMPNR and WDCMV\n" +
                "KKSTJ is between FDNQ and CPV\n" +
                "JFGJM is +226,+153 from DMQR\n" +
                "HQQMC is between CJG and TCTTW\n" +
                "VMP is at 12847,16067\n" +
                "KVH is between NRBSP and BGRSS\n" +
                "WWVD is between JMFGN and RHSPRF\n" +
                "CDDSVR is between SVKFB and BFMJQP\n" +
                "HGQGT is between KHPDQH and HVQV\n" +
                "SWRK is between PMF and DM\n" +
                "CVQS is at 12861,15901\n" +
                "JNSF is between MNBHWW and SCSG\n" +
                "GFK is between KRTHT and QHGVW\n" +
                "BKGKP is between PBBH and JKDW\n" +
                "PTNK is at 12472,16212\n" +
                "JFQVQ is -46,+34 from KTTJH\n" +
                "NPVWS is +11,+30 from FJNT\n" +
                "DQNT is between HWCTJF and BGV\n" +
                "KVKKH is -83,-114 from GTRM\n" +
                "HGGDVW is +42,+193 from GGV\n" +
                "KN is +185,-67 from DWWJ\n" +
                "NVBMM is between VJNRD and TM\n" +
                "SQTK is +74,+139 from GSQVVR\n" +
                "MSMKM is +103,+214 from WQGPRF\n" +
                "PRDG is -27,-176 from PKRVD\n" +
                "VBMQV is between SDWWS and QNBVG\n" +
                "PQM is between CKKFK and SRVMHC\n" +
                "NGWG is +47,-266 from GWNGF\n" +
                "HQFKJF is between THNFJ and FFRTR\n" +
                "VSQ is -133,-162 from PKK\n" +
                "THJJMT is +178,-156 from FMHV\n" +
                "GHHPQJ is -110,+11 from CQSF\n" +
                "KN is +185,-67 from WGBK\n" +
                "BP is +79,-268 from HJCDC\n" +
                "JFGP is +198,+31 from MKWWKJ\n" +
                "BCSKQN is +206,-3 from JDW\n" +
                "MQNGF is between SJV and NCK\n" +
                "TQPP is at 11820,16148\n" +
                "MBSHKG is -152,-6 from CVQS\n" +
                "RKNVP is +99,+233 from KJTJGH\n" +
                "NNNBJ is between VGCPKT and FP\n" +
                "QFMR is +144,-165 from VMR\n" +
                "HGQGT is at 11717,16572\n" +
                "KBCVPK is at 11998,15953\n" +
                "DDB is -146,-290 from KCF\n" +
                "DSGNS is between NMRDG and BMCCM\n" +
                "RK is at 12921,16863\n" +
                "FQJRTR is between FMGRJ and FNSVJR\n" +
                "BRQGRW is between KJK and MTMJJ\n" +
                "TT is +157,+205 from WNTP\n" +
                "QJKQKP is between WBTJGB and SWGFNP\n" +
                "WR is between WTJVCC and BRBNRJ\n" +
                "RCWQ is between DW and FVHF\n" +
                "BPK is between WFPG and FTTW\n" +
                "HHSHGH is between WBHMN and JRT\n" +
                "JSQK is between GFS and GDPSW\n" +
                "TC is -70,+44 from HTTM\n" +
                "WMS is at 11940,15945\n" +
                "MDTJ is +71,+30 from WG\n" +
                "GHH is +186,+212 from TNTWGG\n" +
                "JJDNQF is between FJNT and PVDRQ\n" +
                "NDTCP is at 11872,15623\n" +
                "PBTSD is +80,+95 from SRP\n" +
                "CRFN is +120,+36 from TH\n" +
                "CKCSGS is between WQ and PCGGS\n" +
                "TJFV is between PWDHNJ and PJC\n" +
                "RJGBTH is between GMC and CBNM\n" +
                "NMW is between FH and BGS\n" +
                "DRSHQM is at 11233,16033\n" +
                "JGSBQV is between MQJ and HHMK\n" +
                "WWPRT is +199,-64 from MMVTV\n" +
                "MKFDG is between NM and KNGQ\n" +
                "HBR is -23,+235 from SPPBK\n" +
                "SP is -313,+349 from QNV\n" +
                "KQ is between RSMNJ and BM\n" +
                "SSG is between VMVF and VHHF\n" +
                "GJD is between KBHS and PNW\n" +
                "NFBCK is between BTCS and BGBQ\n" +
                "HDHW is -12,-111 from NH\n" +
                "HGR is between BJCMKJ and RG\n" +
                "PTNK is between DJQCS and NWD\n" +
                "SVGQC is between HBGSH and WVBMR\n" +
                "JD is +384,+2 from CWTT\n" +
                "BSFM is -244,-163 from PCS\n" +
                "PBDDR is between JTFF and BRVJS\n" +
                "VKBKRG is at 11632,15901\n" +
                "BS is between NB and VKBRV\n" +
                "PNKHBC is between THNFJ and FFRTR\n" +
                "VFHRJF is -171,-38 from GFBSK\n" +
                "KVFFT is +146,+290 from TKVDB\n" +
                "JNVSWF is between MDJMNM and PM\n" +
                "PD is between GQNF and SFS\n" +
                "KQTSCJ is -169,+192 from CJS\n" +
                "TJNPRD is at 13139,16062\n" +
                "CGKNPB is at 12073,15442\n" +
                "CJ is between RH and SRKWG\n" +
                "SRVMHC is -116,+103 from VFR\n" +
                "PWJGM is -19,-270 from SMDQN\n" +
                "FNN is between GK and KQKFR\n" +
                "GHHT is between MTN and SMDBNH\n" +
                "TRM is +124,-72 from NQ\n" +
                "WBTJGB is -273,+429 from FHG\n" +
                "NR is -21,-11 from PT\n" +
                "CQVNWS is -141,-130 from RSMNJ\n" +
                "CKM is at 12829,15861\n" +
                "WHV is between NPVWS and QPQF\n" +
                "KVH is between CDDSVR and NWD\n" +
                "WB is between PBDDR and MVC\n" +
                "DVQ is between HTVPG and BBSKQ\n" +
                "MQGRSM is -9,-122 from FDBKS\n" +
                "MRSNTG is -66,+45 from NDBT\n" +
                "RCJCCF is between NKBDWR and WMP\n" +
                "KJKCN is at 12126,15775\n" +
                "NDTCP is between MVGRDN and MGCDWN\n" +
                "JJMP is between JKFVC and BG\n" +
                "PCGGS is +69,+40 from WTVN\n" +
                "CRFN is +104,-121 from PKK\n" +
                "TS is between BJ and TNKNM\n" +
                "CW is between HWC and CBHMGW\n" +
                "HCKSSD is between FNNBVM and VHK\n" +
                "JSJW is between KR and BD\n" +
                "RWMN is +335,+201 from MJPBK\n" +
                "HQFKJF is -51,-60 from PPQG\n" +
                "NFBCK is at 12702,16191\n" +
                "QPSS is between WSPS and KFWDD\n" +
                "VFFKMH is between JSG and BJBNC\n" +
                "DNVHFF is between MVGRDN and MGCDWN\n" +
                "CSNPWW is +186,+212 from TNTWGG\n" +
                "TRM is at 12371,15551\n" +
                "JTJWH is between HBGSH and WVBMR\n" +
                "RBPWWW is at 13044,15534\n" +
                "NCTJG is between CKM and NHHMT\n" +
                "BP is +79,-268 from KK\n" +
                "PHH is at 12880,16302\n" +
                "FJFMPV is at 12737,15912\n" +
                "VGS is between QQRWBP and WB\n" +
                "QGMNH is at 12466,16638\n" +
                "QH is between DVQVG and KQ\n" +
                "SDQHP is at 13230,16226\n" +
                "HBCBQ is between QM and SNKS\n" +
                "FW is -171,+48 from BQTN\n" +
                "DPTWB is +96,+174 from FGWM\n" +
                "SPPBK is -11,+114 from CBG\n" +
                "JSHPHQ is +23,-88 from CJG\n" +
                "KSQ is +5,+173 from FVQDBB\n" +
                "SDQ is +300,-254 from GDFH\n" +
                "JH is -9,-136 from BQGJCM\n" +
                "CW is between QHK and PGNMT\n" +
                "FMW is at 12942,17223\n" +
                "WWFNH is between SJNBNM and KNR\n" +
                "NNPDQK is +12,+111 from NFKC\n" +
                "WJV is -182,+157 from FC\n" +
                "SMDQN is at 12496,15538\n" +
                "QG is at 12924,16753\n" +
                "PN is at 12593,15822\n" +
                "KMPCN is -225,+91 from HJCDC\n" +
                "MDPGRP is +215,+61 from R\n" +
                "JQ is between KQKFR and GK\n" +
                "WT is between HQQMC and SMM\n" +
                "WKST is between GGV and RV\n" +
                "VTKB is at 13164,15850\n" +
                "GTCND is -11,+114 from CBG\n" +
                "JNFMQS is between MSMKM and RVKB\n" +
                "JJMP is between JKFVC and KFWWG\n" +
                "PD is between RNN and SNK\n" +
                "HMHFR is between VFHN and QD\n" +
                "KTDF is at 12550,15114\n" +
                "KVQDB is -76,-21 from HBR\n" +
                "DVDB is -197,+133 from FWKGRS\n" +
                "QFN is at 12220,15455\n" +
                "RP is -25,+79 from HHFKF\n" +
                "NDBTR is between VMJD and MW\n" +
                "PWJGM is -19,-270 from BNFFD\n" +
                "PHH is +99,+233 from KJTJGH\n" +
                "JK is between DQNT and RWG\n" +
                "BFMJ is at 11794,16499\n" +
                "NWBWQ is -280,-56 from DNVHFF\n" +
                "CKBQH is between VGCPKT and FP\n" +
                "FQVRQ is between PGMSJN and CSKMM\n" +
                "QC is +80,+95 from SRP\n" +
                "CTSBFW is between TWDHCT and HVQV\n" +
                "SVKFB is -124,+183 from BMCCM\n" +
                "TSHB is between KVFFT and KCF\n" +
                "QBQSN is +13,+230 from DVQHJN\n" +
                "SSG is between VHHF and MHQS\n" +
                "WBHMN is +109,-57 from HNKN\n" +
                "WDCMV is -245,+252 from GHJG\n" +
                "RCWQ is between NRBSP and BGRSS\n" +
                "GGC is -2,-131 from CMQC\n" +
                "VBMQV is between FK and QNBVG\n" +
                "BSMJG is at 12576,16481\n" +
                "CT is +30,-45 from HWVDT\n" +
                "JGSBQV is +169,-40 from QJJG\n" +
                "CQFCPN is +75,-167 from BBNKST\n" +
                "KPD is -61,-7 from GQNF\n" +
                "HNK is between WWFNH and JNFMQS\n" +
                "QS is between RGRW and JSSRBK\n" +
                "PNKHBC is -79,-167 from JR\n" +
                "QRFJR is -125,-236 from SMDKV\n" +
                "GBMG is between GHJG and FWFHN\n" +
                "THQHQM is -84,-121 from QTHGQG\n" +
                "JK is between BF and FBTH\n" +
                "TCTTW is between NFF and MKH\n" +
                "MDPGRP is +215,+61 from BGV\n" +
                "HMRNCQ is between RGRW and JSSRBK\n" +
                "FK is between WMP and GSW\n" +
                "GSW is between CTRDH and CBMKBM\n" +
                "FT is at 11165,15585\n" +
                "NMRDG is +124,-183 from BFMJQP\n" +
                "NCR is at 13176,15942\n" +
                "HQ is -209,-21 from QCVKW\n" +
                "MFB is +375,+59 from RBRWK\n" +
                "KBCVPK is between BB and KPQ\n" +
                "BWSH is +46,-34 from JBQ\n" +
                "JKDW is -9,+18 from RW\n" +
                "FM is between GP and KJ\n" +
                "BKHB is between VSFC and MWCDJ\n" +
                "TJCT is -232,+218 from WGBK\n" +
                "VFHN is at 10948,15566\n" +
                "HK is between WT and KK\n" +
                "HPS is +273,-429 from SWGFNP\n" +
                "MQNGF is between KVQDB and SJV\n" +
                "SGCKD is +116,-103 from CKKFK\n" +
                "JHPSRF is +237,+24 from HB\n" +
                "HNTVQN is between GDCKKC and FTFJ\n" +
                "DDCJVJ is +326,-129 from SF\n" +
                "GWNGF is between TNSBNF and WQCTDV\n" +
                "BBCCJ is between VFR and SGCKD\n" +
                "GPWQS is -263,-5 from DRVFFJ\n" +
                "BM is +141,+130 from NGF\n" +
                "RVQF is -226,-153 from RWQWKR\n" +
                "WRTQG is between DP and NKF\n" +
                "CTJDSH is between RVQF and DMQR\n" +
                "GP is between DJJDS and SD\n" +
                "RBRWK is between VHSR and CWTT\n" +
                "DVDB is between KKW and DJCNGC\n" +
                "KB is between FSGNFQ and CGCBN\n" +
                "VD is -257,-139 from QM\n" +
                "BGWMJR is +92,+41 from TSHB\n" +
                "WSPS is -36,-160 from FBTH\n" +
                "MTDT is -63,+107 from BRBNRJ\n" +
                "VQTKWH is between VQN and BRQGRW\n" +
                "WRT is -183,-144 from DVQVG\n" +
                "SP is -313,+349 from PMF\n" +
                "NNJFHV is at 12427,14804\n" +
                "GFS is +40,-132 from VMP\n" +
                "WGD is between X and TDWW\n" +
                "NNJFHV is +24,+206 from TJP\n" +
                "CMQ is between CTRDH and CBMKBM\n" +
                "R is between KKSTJ and VMSMD\n" +
                "TNPKMH is -136,-22 from FSWWF\n" +
                "RDJF is at 12128,16183\n" +
                "RP is at 11879,16426\n" +
                "JKCS is between FC and TSQDF\n" +
                "QGPS is +114,+108 from DGWSB\n" +
                "PVF is at 12967,15904\n" +
                "GNM is +25,+142 from PVHSW\n" +
                "BG is +108,+164 from KB\n" +
                "DSDJH is -251,+139 from HQ\n" +
                "NNCFJV is between HFSTWP and RVDFT\n" +
                "MFB is +375,+59 from QBHQ\n" +
                "NFFMJ is between CTJDSH and NRQDB\n" +
                "PMVQF is +326,-129 from SF\n" +
                "TN is between SKFP and BKHB\n" +
                "JSHPHQ is +23,-88 from TGMVFG\n" +
                "WGD is between TDWW and RHD\n" +
                "VDVWS is -15,-130 from PPFFCW\n" +
                "JMFGN is between QTGHFC and RRBSNM\n" +
                "NGCD is between DJCFCN and NQHJJR\n" +
                "QS is +197,-42 from CCQDS\n" +
                "HNK is between BFMJ and PFSNFC\n" +
                "MWBQB is at 12296,15686\n" +
                "JBQD is +125,+42 from PMCT\n" +
                "DPQGF is between VHRTPB and HVHHC\n" +
                "HGGDVW is +42,+193 from WWVD\n" +
                "JDW is -9,-136 from BQGJCM\n" +
                "KJKCN is between GNS and MRSNTG\n" +
                "JDV is +75,-167 from BBNKST\n" +
                "CF is between KCP and RKJ\n" +
                "SGPQ is between FNMGDH and TPFG\n" +
                "DJB is +30,-45 from HWVDT\n" +
                "HKMKPC is at 13222,15931\n" +
                "DW is +3,-52 from SKSHKS\n" +
                "RHD is between HR and CGCBFH\n" +
                "NHKPC is between BJBNC and JSG\n" +
                "JSDNK is -133,-62 from PCS\n" +
                "VBKMG is +192,+78 from DJB\n" +
                "HW is between PPDDSG and TFVVG\n" +
                "GNS is at 11867,15504\n" +
                "QG is between CCNBBS and GNCMT\n" +
                "FBJN is between BSPKS and RHSPRF\n" +
                "SDF is between MQJ and HHMK\n" +
                "FPDH is between TPF and PMT\n" +
                "MN is between MB and QNQPPT\n" +
                "HN is between FS and NRJQCW\n" +
                "NKHN is +169,-192 from NWK\n" +
                "PVQQS is between SB and PQS\n" +
                "CGCBN is +124,-66 from SVFBVF\n" +
                "TGMVFG is between KWCP and QTHGQG\n" +
                "SHVRDD is -199,+64 from CGMN\n" +
                "BN is between FJGTK and HGJFJ\n" +
                "SDCGJD is between BQJRV and RBPWWW\n" +
                "RVHM is between GBFBN and HHKBDP\n" +
                "RQRV is +9,-18 from PBBH\n" +
                "KSQ is +5,+173 from DCBD\n" +
                "GDCKKC is between RG and BJCMKJ\n" +
                "RKRHCH is at 11735,15959\n" +
                "TQPRR is between CGMN and WWPRT\n" +
                "HJ is between HVPRQM and CFVSQ\n" +
                "VMR is -148,-83 from VFFKMH\n" +
                "PHVTJ is +24,+206 from TJP\n" +
                "SHHWW is between VHTVK and VTKB\n" +
                "HNTVQN is -213,+19 from RWHMP\n" +
                "HHSHGH is between TNPKMH and JRT\n" +
                "WKJ is -157,-205 from SQP\n" +
                "RC is -244,-273 from HJ\n" +
                "GGC is between FN and CFD\n" +
                "NCK is between CCDKM and WGM\n" +
                "FS is between NKHN and CJS\n" +
                "DRPWJP is between NWRFW and BHVWG\n" +
                "MTFQJ is at 11534,16520\n" +
                "QNV is between TKVDB and DDB\n" +
                "MWBQB is between PMT and TPF\n" +
                "MHQS is between SDKC and SSVK\n" +
                "VDVWS is at 12716,15326\n" +
                "FMB is between PWQH and PMNW\n" +
                "BWMQ is at 12022,15979\n" +
                "RVHM is -182,-246 from CC\n" +
                "JMS is between WQGPRF and DQWJ\n" +
                "PHWK is -291,+99 from HB\n" +
                "QJKQKP is between QBVW and FJSP\n" +
                "KNGQ is +333,-198 from TFVVG\n" +
                "CCDKM is +244,+353 from CBHMGW\n" +
                "MQGRSM is -119,+39 from CJJ\n" +
                "WBJQQ is between NFKC and HDHW\n" +
                "NR is +16,-241 from RNN\n" +
                "QGMNH is between PMNW and BSMJG\n" +
                "KHPDQH is at 11576,16706\n" +
                "MMWMPK is +69,-275 from FTFJ\n" +
                "KHDR is -70,+44 from HTTM\n" +
                "KNR is -130,+237 from BB\n" +
                "GPKK is between FVV and BT\n" +
                "JPJQ is +171,+23 from BMPFR\n" +
                "QWBCN is between NGMKQ and WNNNWJ\n" +
                "RDTBNS is between WKJ and WNTP\n" +
                "NQHJJR is at 12274,15186\n" +
                "HP is +124,-72 from NQ\n" +
                "RK is between FMW and TPFG\n" +
                "VJ is between QFD and BKHWSR\n" +
                "BPPK is -158,+62 from MPTP\n" +
                "PVQQS is between HGJFJ and FJGTK\n" +
                "FJ is at 11549,15523\n" +
                "QP is -106,-138 from BSPKS\n" +
                "BTCS is at 12658,16050\n" +
                "CNMCTF is between JFQVQ and JBQ\n" +
                "JKT is -94,+72 from GHHPQJ\n" +
                "SVV is between JJDNQF and JKT\n" +
                "DKNHRF is between HVHHC and VHRTPB\n" +
                "PN is between RQRV and RW\n" +
                "RWG is -205,-103 from GHH\n" +
                "BS is between CMR and WP\n" +
                "TH is at 12596,15982\n" +
                "VHSR is between DGHD and SDWWS\n" +
                "FTNBFW is between MMRDHS and DJQCS\n" +
                "JSDNK is -133,-62 from JTJWH\n" +
                "NKBDWR is between JWS and JBN\n" +
                "HDQNG is +96,+174 from FGWM\n" +
                "SDDCHD is +38,+133 from DJJDS\n" +
                "NCSB is +43,-276 from CFD\n" +
                "CVJ is between BWSH and KTTJH\n" +
                "KWBTF is -63,+337 from CBNM\n" +
                "JKNR is between SDF and WRF\n" +
                "TGSKBK is -49,+432 from HVPRQM\n" +
                "QRFJR is -125,-236 from HDQNG\n" +
                "JPJQ is +171,+23 from MBSHKG\n" +
                "PHWK is -291,+99 from TC\n" +
                "PVDRQ is -11,-30 from QPQF\n" +
                "QBDJNK is between QW and PRT";

        String[] ss = input1.split("\n");

        Map<String, Point> points = new HashMap<>();
        Map<String, String> extraPoints = new HashMap<>();

        for (String s : ss) {
            System.out.println(s);
            String key = s.split(" ")[0];
            if (s.contains("is at")) {
                String coords = s.split(" ")[3];
                points.put(key, new Point(Integer.parseInt(coords.split(",")[0]), Integer.parseInt(coords.split(",")[1])));
            } else {
                if (s.contains("from")) {
                    extraPoints.put(key, s);
                    extraPoints.put(s.split(" ")[4], s);
                }
                if (s.contains("between")) {
                    extraPoints.put(key, s);
                    extraPoints.put(s.split(" ")[3], s);
                    extraPoints.put(s.split(" ")[5], s);
                }
            }
        }
        while (true) {
            int count = 0;
            for (String s : ss) {
                if (s.contains("is between")) {
                    String t0 = s.split(" ")[0];
                    String t1 = s.split(" ")[3];
                    String t2 = s.split(" ")[5];
                    int c = 0;
                    int k = 0;
                    if (!points.containsKey(t0)) {
                        c = 1;
                        k++;
                    }
                    if (!points.containsKey(t1)) {
                        c = 2;
                        k++;
                    }
                    if (!points.containsKey(t2)) {
                        c = 3;
                        k++;
                    }
                    if (k == 1) {
                        count++;
                        if (c == 1) {
                            // compute t0 from t1 and t2
                            int x = points.get(t1).x;
                            int y = points.get(t1).y;

                            int x2 = points.get(t2).x;
                            int y2 = points.get(t2).y;

                            Point p = new Point((x2 + x) / 2, (y2 + y) / 2);
                            points.put(t0, p);
                        }
                        if (c == 2) {
                            // compute t1 from t0 and t2
                            int x = points.get(t0).x;
                            int y = points.get(t0).y;

                            int x2 = points.get(t2).x;
                            int y2 = points.get(t2).y;

                            Point p = new Point(2 * x - x2, 2 * y - y2);
                            points.put(t1, p);
                        }
                        if (c == 3) {
                            // compute t2 from t1 and t0
                            int x = points.get(t0).x;
                            int y = points.get(t0).y;

                            int x2 = points.get(t1).x;
                            int y2 = points.get(t1).y;

                            Point p = new Point(2 * x - x2, 2 * y - y2);
                            points.put(t2, p);
                        }

                    }
                }
                if (s.contains("from")) {
                    String t0 = s.split(" ")[0];
                    String t1 = s.split(" ")[4];
                    int c = 0;
                    int k = 0;
                    if (points.containsKey(t0)) {
                        k++;
                        c = 1;
                    }
                    if (points.containsKey(t1)) {
                        k++;
                        c = 2;
                    }
                    if (k == 1) {
                        count++;
                        String coords = s.split(" ")[2];
                        if (c == 1 && !points.containsKey(t1)) {
                            int x = points.get(t0).x;
                            int y = points.get(t0).y;
                            Point p = new Point(x + Integer.parseInt(coords.split(",")[0])
                                    , y + Integer.parseInt(coords.split(",")[1]));
                            points.put(t1, p);
                        }
                        if (c == 2 && !points.containsKey(t0)) {
                            int x = points.get(t1).x;
                            int y = points.get(t1).y;
                            Point p = new Point(x - Integer.parseInt(coords.split(",")[0])
                                    , y - Integer.parseInt(coords.split(",")[1]));
                            points.put(t0, p);
                        }
                    }
                }
            }
            System.out.println(count);
            if (count == 0) {
                break;
            }
        }

        System.out.println("aaa");

        for (String s : points.keySet()) {
                if (extraPoints.containsKey(s)) {
                    System.out.println(s);
                }
        }

//        while (true) {
//            int aux = 0;
//            for (String si : extraPoints.keySet()) {
//                String stringPoint = extraPoints.get(si);
//                if (stringPoint != null && stringPoint.contains("between")) {
//                    String a = stringPoint.split(" ")[3];
//                    String b = stringPoint.split(" ")[5];
//                    if (points.containsKey(a)) {
//                        count++;
//                    }
//                    if (points.containsKey(b)) {
//                        count++;
//                    }
//                    if (points.containsKey(si)) {
//                        count++;
//                    }
//                    String key1 = stringPoint.split(" ")[5];
//                    if (!points.containsKey(key1) && !extraPoints.containsKey(key1)) {
//                        aux++;
//                    }
//                }
//
//                if (stringPoint != null && stringPoint.contains("from")) {
//                    String key = stringPoint.split(" ")[4];
//                    if (!points.containsKey(key) && !extraPoints.containsKey(key)) {
//                        aux.put(key, stringPoint);
//                    }
//                }
//            }
//            if (aux == 0) {
//                break;
//            }
//        }

//        System.out.println(points.get(shovel).x);
//        System.out.println(points.get(shovel).y);
        System.out.println("555");

        for (String s : points.keySet()) {
            System.out.println(s + " is at " + points.get(s).x + "," + points.get(s).y);
        }
    }
// TC == HB
}
