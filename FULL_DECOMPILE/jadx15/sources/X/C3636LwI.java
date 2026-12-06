package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.FDSButton;
import com.facebook.fds.text.FDSText;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.oxygen.preloads.integration.install.fb4a.barcelonasocialproofscreen.PreloadsSocialProofInstallActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LwI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3636LwI extends 1NX {
    public static final CallerContext A04 = CallerContext.A0A("PreloadsSocialProofInstallScreen");
    public FbUserSession A00;
    public WDG A01;
    public Xc7 A02;
    public boolean A03;

    private final int A03() {
        int iA09 = 18k.A09(1B2.A06(), 72621020735406537L);
        if (iA09 == 1) {
            return 2132021603;
        }
        if (iA09 == 2) {
            return 2132021604;
        }
        if (iA09 != 3) {
            return iA09 != 4 ? 2132021602 : 2132021606;
        }
        return 2132021605;
    }

    private final int A04() {
        int iA09 = 18k.A09(1B2.A06(), 72621020735341000L);
        if (iA09 == 1) {
            return 2132021597;
        }
        if (iA09 == 2) {
            return 2132021598;
        }
        if (iA09 == 3) {
            return 2132021599;
        }
        if (iA09 != 4) {
            return iA09 != 5 ? 2132021596 : 2132021601;
        }
        return 2132021600;
    }

    public static final int A05() {
        int iA09 = 18k.A09(1B2.A06(), 72621020735799755L);
        if (iA09 == 1) {
            return 2132030162;
        }
        if (iA09 == 2) {
            return 2132030163;
        }
        if (iA09 != 3) {
            return iA09 != 4 ? 2132021601 : 2132030165;
        }
        return 2132030164;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final C5415MpW A06(Context context, String str, Function1 function1) throws 0Up {
        NOZ noz = new NOZ(str, 12, function1);
        Integer num = 0Rv.A00;
        csz.A0n(context);
        EnumC4090MBk enumC4090MBk = EnumC4090MBk.LEVEL_2;
        MME mme = new MME();
        mme.A00 = context;
        mme.A03 = null;
        mme.A04 = num;
        mme.A05 = num;
        mme.A02 = enumC4090MBk;
        mme.A01 = new SpannableStringBuilder();
        mme.A06 = 001.A0z();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        noz.invoke(mme);
        SpannableStringBuilder spannableStringBuilder = mme.A01;
        List listA1O = QJb.A1O(mme.A06);
        csz.A0n(spannableStringBuilder);
        csz.A0o(listA1O);
        C5415MpW c5415MpW = new C5415MpW();
        c5415MpW.A02 = spannableStringBuilder;
        c5415MpW.A01 = listA1O;
        c5415MpW.A00 = spannableStringBuilder;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5415MpW;
    }

    private final 1Jx A07(Activity activity, FbUserSession fbUserSession, 2Vu r6, WDG wdg, boolean z) {
        if (wdg != null) {
            if (!18k.A1Y(1B2.A06(), 72339545760009261L)) {
                wdg.A01(z);
                Xc7 xc7 = this.A02;
                csz.A0n(fbUserSession);
                csz.A0o(xc7);
                C3350Lre c3350Lre = new C3350Lre();
                c3350Lre.A00 = fbUserSession;
                c3350Lre.A03 = xc7;
                c3350Lre.A02 = wdg;
                c3350Lre.A04 = z;
                c3350Lre.A01 = r6;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c3350Lre;
            }
            Xd4 xd4 = new Xd4(activity);
            xd4.A06 = 000.A00(45);
            Boolean boolA0M = 001.A0M();
            xd4.A01 = boolA0M;
            xd4.A00 = boolA0M;
            Xc7 xc8 = this.A02;
            xd4.A0C = xc8.A05;
            xd4.A0B = xc8.A04;
            xd4.A08 = xc8.A00;
            xd4.A09 = xc8.A01;
            xd4.A0A = xc8.A07;
            xd4.A05 = xc8.A03;
            if (0e7.A07(xd4.A0F, Xd4.A00(xd4))) {
                19H.A01(16538).orNull();
            }
            activity.finish();
        }
        return AbstractC1600L6t.A0P();
    }

    private final 2IP A08(Activity activity, 1Jx r34, 1PS r35, 65P r36, 2Vu r37, 2Vu r38, XJU xju, YYM yym, XWI xwi, boolean z, boolean z2, boolean z3) {
        LGM lgmA0C;
        String strA0I;
        if (z3) {
            1Rt r17 = 2H1.A0x(2H1.A02(2QL.A0Q(1Rt.A02, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null)), 1S9.A06(2ZT.A09(r36)), (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, 1S9.A06(2ZT.A06(r36)));
            2JR r22 = 2JR.A05;
            ArrayList arrayListA0z = 001.A0z();
            if (z2) {
                arrayListA0z.add(r34);
            }
            String strA0I2 = 2ZT.A0I(r36, 2132026575);
            Integer num = 0Rv.A00;
            arrayListA0z.add(new FDSButton(null, null, num, num, num, strA0I2, L89.A00(activity, this, xwi, 52), false, true, false));
            return new 2IP(r17, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r22, (5tT) null, (String) null, arrayListA0z, false);
        }
        LH0 lh0 = new LH0(r35);
        lh0.A04 = true;
        lh0.A03 = 4HX.A1X(r37);
        lh0.A00 = iIP.A02;
        lh0.A0P(2ZT.A0I(r36, 2132040713));
        lh0.A0L(2J8.A0A, 10.0f);
        if (!z || xju == null) {
            lgmA0C = AbstractC5347Mmr.A0C(r35);
            strA0I = 2ZT.A0I(r36, 2132040713);
        } else {
            lgmA0C = AbstractC5347Mmr.A0C(r35);
            strA0I = Fv5.A0y(r36, xju.A01, xju.A00, 2132040714);
        }
        lgmA0C.A0X(strA0I);
        lh0.A01 = lgmA0C;
        lh0.A02 = new 2LP((1PS) null, (Function0) null, L8W.A03(r37, 115));
        1Jx r8 = lh0.A0D(A04);
        boolean zA1X = 4HX.A1X(r38);
        1Rt r7 = 2H1.A02(2QL.A0Q(1Rt.A02, (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null));
        if (zA1X) {
            1Rt r9 = Fv8.A0W(r7, 2ZT.A09(r36), 2ZT.A0C(r36, 2132410429));
            2JR r13 = 2JR.A05;
            ArrayList arrayListA0z2 = 001.A0z();
            arrayListA0z2.add(A07(activity, this.A00, r38, this.A01, 4HX.A1X(r37)));
            return new 2IP(r9, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r13, (5tT) null, (String) null, arrayListA0z2, false);
        }
        1Rt r23 = 2H1.A0x(r7, 1S9.A06(2ZT.A09(r36)), (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, 1S9.A06(2ZT.A06(r36)));
        2JR r27 = 2JR.A05;
        ArrayList arrayListA0z3 = 001.A0z();
        if (z2) {
            arrayListA0z3.add(r34);
        }
        if (r8 != null) {
            arrayListA0z3.add(r8);
        }
        String strA0I3 = 2ZT.A0I(r36, 2132026575);
        Integer num2 = 0Rv.A00;
        arrayListA0z3.add(new FDSButton(null, null, num2, num2, num2, strA0I3, L8U.A00(r38, yym, this, xwi, 28), false, true, false));
        return new 2IP(r23, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r27, (5tT) null, (String) null, arrayListA0z3, false);
    }

    public static final void A09(Context context, String str) {
        Uri uriA07 = 09E.A07(str);
        if (uriA07 == null) {
            0sS.A0F("PreloadsSocialProofInstallScreen", "Skipping ZARI legal link with unparseable url");
            return;
        }
        try {
            Dhh.A0V().A0A(context, 4HW.A0F(uriA07).addCategory(QJC.A00(3)));
        } catch (Exception e) {
            0sS.A0I("PreloadsSocialProofInstallScreen", "Failed to open ZARI legal link", e);
        }
    }

    public static final void A0A(C3636LwI c3636LwI, YYM yym, boolean z) {
        c3636LwI.A01.A00(new Wb4(yym == null ? 0Rv.A0N : 0Rv.A00, 4NS.A0N()));
        double dCurrentTimeMillis = System.currentTimeMillis() - PreloadsSocialProofInstallActivity.A03;
        FbUserSession fbUserSession = c3636LwI.A00;
        String strA0b = 0SF.A0b(c3636LwI.A02.A04, "_install");
        if (dCurrentTimeMillis < 0.0d) {
            dCurrentTimeMillis = 0.0d;
        }
        XWI.A00(fbUserSession, Boolean.valueOf(z), Double.valueOf(dCurrentTimeMillis), strA0b, -1L);
    }

    public static final boolean A0B(C2471Lcf c2471Lcf, String str) {
        List list;
        if (c2471Lcf != null && (list = c2471Lcf.A02) != null && (!(list instanceof Collection) || !list.isEmpty())) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (csz.areEqual(((C2388LbB) it.next()).A00, str)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:106:0x050f  */
    /* JADX WARN: Code duplicated, block: B:107:0x0517  */
    /* JADX WARN: Code duplicated, block: B:109:0x051b  */
    /* JADX WARN: Code duplicated, block: B:110:0x051f  */
    /* JADX WARN: Code duplicated, block: B:111:0x0522  */
    /* JADX WARN: Code duplicated, block: B:112:0x0525  */
    /* JADX WARN: Code duplicated, block: B:114:0x0531  */
    /* JADX WARN: Code duplicated, block: B:116:0x0537  */
    /* JADX WARN: Code duplicated, block: B:118:0x057d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x057f  */
    /* JADX WARN: Code duplicated, block: B:121:0x0587  */
    /* JADX WARN: Code duplicated, block: B:124:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:126:0x05c6  */
    /* JADX WARN: Code duplicated, block: B:129:0x0608  */
    /* JADX WARN: Code duplicated, block: B:132:0x06b6  */
    /* JADX WARN: Code duplicated, block: B:140:0x072e  */
    /* JADX WARN: Code duplicated, block: B:141:0x0737  */
    /* JADX WARN: Code duplicated, block: B:143:0x073c  */
    /* JADX WARN: Code duplicated, block: B:146:0x0755  */
    /* JADX WARN: Code duplicated, block: B:149:0x0764  */
    /* JADX WARN: Code duplicated, block: B:151:0x0793  */
    /* JADX WARN: Code duplicated, block: B:153:0x07b7  */
    /* JADX WARN: Code duplicated, block: B:160:0x0804  */
    /* JADX WARN: Code duplicated, block: B:163:0x0842 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:164:0x0844  */
    /* JADX WARN: Code duplicated, block: B:168:0x0856  */
    /* JADX WARN: Code duplicated, block: B:173:0x0870  */
    /* JADX WARN: Code duplicated, block: B:175:0x08c0  */
    /* JADX WARN: Code duplicated, block: B:34:0x016d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0187 A[PHI: r50
      0x0187: PHI (r50v1 boolean) = (r50v6 boolean), (r50v6 boolean), (r50v7 boolean) binds: [B:44:0x0181, B:46:0x0185, B:43:0x017f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:50:0x0191  */
    /* JADX WARN: Code duplicated, block: B:52:0x0196  */
    /* JADX WARN: Code duplicated, block: B:54:0x019a  */
    /* JADX WARN: Code duplicated, block: B:56:0x019e  */
    /* JADX WARN: Code duplicated, block: B:59:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:62:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:65:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:67:0x0250  */
    /* JADX WARN: Code duplicated, block: B:71:0x029c  */
    /* JADX WARN: Code duplicated, block: B:73:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:74:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:76:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:79:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:81:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:88:0x035e  */
    /* JADX WARN: Code duplicated, block: B:90:0x0388  */
    /* JADX WARN: Code duplicated, block: B:93:0x0435 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x0437  */
    /* JADX WARN: Code duplicated, block: B:97:0x0454  */
    /* JADX WARN: Code duplicated, block: B:99:0x0458  */
    /* JADX WARN: Instruction removed from duplicated block: B:119:0x057f, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:141:0x0737, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:50:0x0191, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:54:0x019a, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:79:0x02f2, please report this as an issue */
    public 1Jx render(2Gk r74) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        long jA0C;
        long jA06;
        Integer num;
        String str;
        C3297Lqn c3297Lqn;
        C2441Lc8 c2441Lc8;
        boolean z7;
        20X r2;
        1S9 r1;
        1Rt r14;
        2JS r12;
        ArrayList arrayListA0z;
        String strA0I;
        String strA0I2;
        2IP lhx;
        NVQ nvq;
        NVQ nvq2;
        2JS r10;
        long jA0C2;
        2IP lhx2;
        NVQ nvq3;
        Object obj;
        20X r3;
        Float fA0d;
        1Rz r9;
        C2431Lbs c2431Lbs;
        String str2;
        String str3;
        int i;
        ArrayList arrayListA0z2;
        String str4;
        String str5;
        String strA0I3;
        1Jx r0;
        1PS r20 = Fv3.A0N(r74);
        Context context = r20.A0B;
        19I r4 = 1EB.A00(context, 196711);
        Activity activityA00 = 1QE.A00(context);
        if (activityA00 == null) {
            return AbstractC1600L6t.A0P();
        }
        FbUserSession fbUserSession = this.A00;
        MobileConfigUnsafeContext mobileConfigUnsafeContextA06 = 1B2.A06();
        r74.A09(-1208677058, 0);
        try {
            WDG wdg = this.A01;
            Ynn ynn = (YYM) K22.A00(wdg.A07, r74);
            r74.A07();
            r74.A09(-1208677057, 0);
            L75 l75A04 = L75.A04(134);
            Object[] objArr = 1OA.A00;
            2Vu r30 = ANR.A0U(r74, l75A04, objArr);
            r74.A09(-1208677056, 0);
            2Vu r31 = Fv5.A0I(r74, L75.A04(135), objArr);
            r74.A09(-1208677055, 0);
            boolean zA1W = Fv8.A1W(r74, 2Vk.A01(r74, C1617L7k.A04(mobileConfigUnsafeContextA06, 108), objArr));
            r74.A09(-1208677054, 0);
            2Vu r32 = ANR.A0U(r74, new NMC(zA1W, 2), objArr);
            MobileConfigUnsafeContext mobileConfigUnsafeContext = mobileConfigUnsafeContextA06;
            boolean zBA3 = mobileConfigUnsafeContext.BA3(72339545759288360L);
            r74.A09(-1208677053, 0);
            2Vw.A00(r74, new C6536NLk(1, r4, r74, r30, r31, r32, this, ynn, zBA3, zA1W), new Object[]{Unit.INSTANCE});
            r74.A07();
            XJU xju = ynn instanceof Ynn ? new XJU(context, ynn) : null;
            r74.A09(-1208677052, 0);
            2Vu r17 = Fv5.A0I(r74, L75.A04(132), objArr);
            r74.A09(-1208677051, 0);
            2Vu r46 = Fv5.A0I(r74, L75.A04(133), objArr);
            r74.A09(-1208677050, 0);
            2Vu r57 = Fv5.A0I(r74, L75.A04(130), objArr);
            r74.A09(-1208677049, 0);
            2np r61 = L75.A00(r74, 131);
            0MK r5 = r4.A00;
            Object obj2 = r5.get();
            LGC lgc = new LGC(r20);
            lgc.A0X(2ZT.A0I(r74, 2132018915));
            ((AbstractC1825LGr) lgc).A03 = new 2LP((1PS) null, (Function0) null, new NNX(14, activityA00, r20, r74, this, xju, obj2));
            lgc.A0W(2ZT.A0I(r74, 2132018915));
            2J8 r29 = 2J8.A0A;
            lgc.A0L(r29, 20.0f);
            ((AbstractC1825LGr) lgc).A00 = MCZ.A02;
            CallerContext callerContext = A04;
            1Jx r28 = lgc.A0D(callerContext);
            int iC7V = (int) mobileConfigUnsafeContext.C7V(72621020735603146L);
            if (iC7V != 1) {
                z = iC7V == 4;
            }
            if (iC7V != 3 && iC7V != 4 && iC7V != 5 && iC7V != 6 && iC7V != 7) {
                z2 = false;
                if (iC7V != 2) {
                }
                z4 = this.A03;
                if (!z4) {
                    z5 = iC7V == 7;
                }
                if (iC7V != 5) {
                    z6 = iC7V == 6;
                }
                jA0C = 2ZT.A0C(r74, z ? 2132410450 : 2132410508);
                if (z) {
                    jA06 = 2ZT.A0A(r74);
                    num = 0Rv.A00;
                } else {
                    jA06 = 2ZT.A06(r74);
                    num = 0Rv.A01;
                }
                XWI xwi = (XWI) r5.get();
                str = this.A02.A04;
                csz.A0a(str);
                csz.A0q(fbUserSession, 0);
                csz.A0q(xwi, 1);
                c3297Lqn = new C3297Lqn();
                c3297Lqn.A00 = fbUserSession;
                c3297Lqn.A01 = xwi;
                c3297Lqn.A02 = str;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                c2441Lc8 = (C2441Lc8) r31.getValue();
                if (c2441Lc8 != null) {
                    if (4HX.A1X(r32)) {
                        2JS r21 = 2JS.A04;
                        2JR r22 = 2JR.A03;
                        1Rt r18 = 2QL.A0Q(Fv7.A0W(Fv6.A0O(1Rt.A02, 2ZT.A0C(r74, 2132410381))), (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
                        ArrayList arrayListA0z3 = 001.A0z();
                        csz.A0n(r20);
                        C1821LGn c1821LGn = new C1821LGn(r20);
                        c1821LGn.A00 = gZ6.A02;
                        LH3.A09(callerContext, c1821LGn, arrayListA0z3);
                        return new 2IP(r18, (1S9) null, (1S9) null, (2JS) null, r21, r22, (5tT) null, (String) null, arrayListA0z3, false);
                    }
                    if (zBA3) {
                        z7 = r30.getValue() == null;
                    }
                    r2 = 1Rt.A02;
                    r1 = 1S9.A06(2ZT.A0C(r74, 2132410381));
                    if (z5) {
                        1Rt r63 = 2QL.A0Q(Fv5.A0Q(2H1.A0k(r2, r1, 4HX.A0S(r74, 2132410408)), 100.0f), (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null);
                        r10 = 2JS.A04;
                        ArrayList arrayListA0z4 = 001.A0z();
                        if (A05() == 2132021601) {
                            jA0C2 = 2ZT.A02(r74);
                        } else {
                            jA0C2 = 2ZT.A0C(r74, 2132410429);
                        }
                        arrayListA0z4.add(new 2IP(2QL.A0R(AbstractC1601L6u.A0W(Fv6.A0M(2H1.A09(Fv5.A0b(r2, r74, 2132410691), 2ZT.A02(r74)), jA06), r74, 2132541579), r10), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                        if (z7) {
                            1Rt r210 = 2QL.A0R(Fv6.A0h(r2, 1S9.A06(jA0C2), 1S9.A06(2ZT.A0C(r74, 2132410411)), 2ZT.A0C(r74, 2132410440)), r10);
                            ArrayList arrayListA0z5 = 001.A0z();
                            Fv5.A1F(ANb.A00(0), ANe.A04, Fv5.A0R(Fv4.A0P(r2, 200.0f), 24.0f), arrayListA0z5, r74.Fzs(2J6.A0T()));
                            lhx2 = new 2IP(r210, (1S9) null, (1S9) null, (2JS) null, r10, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false);
                        } else {
                            if (zBA3 || (nvq3 = (NVQ) r30.getValue()) == null || (strA0I = nvq3.AFG().CJg()) == null) {
                            }
                            Integer num2 = 0Rv.A00;
                            lhx2 = new LHX(Layout.Alignment.ALIGN_CENTER, null, null, null, (L78) L78.A02(L78.A00, 1S9.A06(jA0C2), null, null, 1S9.A06(2ZT.A0C(r74, 2132410411)), null, 1S9.A06(2ZT.A0C(r74, 2132410440))).A0L(r10), null, C5078Mgb.A00(strA0I, null, num2), null, MBF.ON_SURFACE, null, null, null, num2, num2, false, true);
                        }
                        arrayListA0z4.add(lhx2);
                        XWI xwi2 = (XWI) r5.get();
                        csz.A0n(fbUserSession);
                        csz.A0o(xwi2);
                        C3506LuA c3506LuA = new C3506LuA();
                        c3506LuA.A00 = fbUserSession;
                        c3506LuA.A01 = xwi2;
                        c3506LuA.A02 = str;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z4.add(c3506LuA);
                        arrayListA0z4.add(A08(activityA00, c3297Lqn, r20, r74, r17, r46, xju, ynn, (XWI) r5.get(), z2, z3, z4));
                        return new 2IP(r63, (1S9) null, (1S9) null, (2JS) null, r10, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false);
                    }
                    r14 = 2QL.A0Q(Fv5.A0Q(2H1.A0k(r2, r1, 4HX.A0S(r74, z6 ? 2132410496 : 2132410470)), 100.0f), (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null);
                    if (z6) {
                        r14 = AbstractC1601L6u.A0W(r14, r74, 2132541576);
                    }
                    r12 = 2JS.A04;
                    arrayListA0z = 001.A0z();
                    if (!z6) {
                        arrayListA0z.add(new 2IP(AbstractC1601L6u.A0W(Fv6.A0M(Fv4.A0S(r2, jA0C), jA06), r74, 2132541577), (1S9) null, (1S9) null, (2JS) null, r12, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                    }
                    if (z7) {
                        1Rt r33 = 2QL.A0R(Fv6.A0R(r2, 2ZT.A08(r74)), r12);
                        ArrayList arrayListA0z6 = 001.A0z();
                        ANb aNbA00 = ANb.A00(0);
                        ANe aNe = ANe.A04;
                        long jA0T = 2J6.A0T();
                        Fv5.A1F(aNbA00, aNe, Fv6.A0J(Fv4.A0P(r2, 200.0f), z ? 24.0f : 20.0f), arrayListA0z6, r74.Fzs(jA0T));
                        Fv5.A1F(ANb.A00(1), aNe, ANS.A0P(2H1.A09(Fv4.A0P(r2, 250.0f), 2J6.A0W()), jA0T), arrayListA0z6, r74.Fzs(jA0T));
                        lhx = new 2IP(r33, (1S9) null, (1S9) null, (2JS) null, r12, (2JR) null, (5tT) null, (String) null, arrayListA0z6, false);
                    } else {
                        if (zBA3) {
                            nvq = (NVQ) r30.getValue();
                            if (nvq != null || (strA0I = nvq.AFG().Cxx()) == null) {
                                strA0I = 2ZT.A0I(r74, A04());
                            }
                            nvq2 = (NVQ) r30.getValue();
                            if (nvq2 != null || (strA0I2 = nvq2.AFG().Cxt()) == null) {
                                strA0I2 = 2ZT.A0I(r74, A03());
                            }
                        } else {
                            strA0I = 2ZT.A0I(r74, A04());
                            strA0I2 = 2ZT.A0I(r74, A03());
                        }
                        Integer num3 = 0Rv.A00;
                        lhx = new LHX(Layout.Alignment.ALIGN_CENTER, null, null, null, (L78) L78.A02(L78.A00, null, null, null, Fv6.A0y(r74), null, null).A0L(r12), new C5072MgU(strA0I2, null), C5078Mgb.A00(strA0I, null, num3), null, MBF.ON_SURFACE, null, null, null, num, num3, false, true);
                    }
                    arrayListA0z.add(lhx);
                    if (!z2 && r28 != null) {
                        arrayListA0z.add(r28);
                    }
                    if (!z3) {
                        arrayListA0z.add(c3297Lqn);
                    }
                    arrayListA0z.add(A08(activityA00, c3297Lqn, r20, r74, r17, r46, xju, ynn, (XWI) r5.get(), z2, z3, z4));
                    return new 2IP(r14, (1S9) null, (1S9) null, (2JS) null, r12, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                }
                obj = r5.get();
                r3 = 1Rt.A02;
                fA0d = 7Bs.A0d();
                1Rt r54 = Fv5.A0Q(2QL.A0Q(r3, (1S9) null, fA0d, (Float) null, (Float) null), 100.0f);
                1Rz r23 = Fv3.A0a();
                1Rt r34 = 2H1.A08(2QL.A0Q(r3, (1S9) null, fA0d, (Float) null, (Float) null), 100.0f);
                L89 l89A00 = L89.A00(c2441Lc8, this, obj, 53);
                long jA07 = ANS.A07();
                r23.A00(AbstractC5327MmX.A01(r74, r34, l89A00, jA07, jA07));
                1Rt r25 = Fv6.A0h(2H1.A08(2QL.A0Q(r3, (1S9) null, (Float) null, ANR.A0i(), (Float) null), 100.0f), 1S9.A06(2ZT.A04(r74)), 1S9.A06(2ZT.A09(r74)), 2ZT.A08(r74));
                r9 = Fv3.A0a();
                if (4HX.A1X(r46)) {
                    if (4HX.A1X(r57)) {
                        r0 = new 2IP(Fv6.A0N(2H1.A08(r3, 100.0f), 2ZT.A09(r74)), (1S9) null, (1S9) null, (2JS) null, 2JS.A04, 2JR.A03, (5tT) null, (String) null, Fv3.A10(AbstractC5347Mmr.A0G(r20).A0D(callerContext), Fv3.A0a()), false);
                    } else {
                        NMU nmu = new NMU(5, r57, obj, ynn, r46, r61, this);
                        c2431Lbs = c2441Lc8.A03;
                        str2 = null;
                        if (c2431Lbs != null) {
                            str3 = c2431Lbs.A00;
                        } else {
                            str3 = null;
                        }
                        if (str3 != null) {
                            i = str3.equalsIgnoreCase("FACEBOOK") ? 2132477216 : 2132477220;
                        }
                        if (c2431Lbs != null && (str2 = c2431Lbs.A04) == null) {
                            str2 = c2431Lbs.A01;
                        }
                        2JS r13 = 2JS.A04;
                        1Rt r43 = Fv6.A0X(2H1.A08(r3, 100.0f), 2ZT.A0A(r74));
                        ArrayList arrayListA0z7 = 001.A0z();
                        arrayListA0z7.add(new 2IP(AbstractC1601L6u.A0W(Fv6.A0Q(2H1.A09(2H1.A0E(r3, 2ZT.A02(r74)), 2ZT.A02(r74)), 2ZT.A04(r74)), r74, i), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                        1Rt r56 = 2QL.A0Q(r3, (1S9) null, fA0d, (Float) null, (Float) null);
                        arrayListA0z2 = 001.A0z();
                        str4 = c2441Lc8.A05;
                        if (str4 != null) {
                            arrayListA0z2.add(new FDSText(1js.A2C, null, 5Hc.A06, null, new C2496Ld7(null, null, null, null, null, null, 0, 524287, 0L, false, false), str4));
                        }
                        if (str2 != null) {
                            arrayListA0z2.add(new FDSText(1js.A1h, (L78) AbstractC1610L7d.A07(L78.A00, Fv6.A0u(6)), 5Hc.A0M, null, new C2496Ld7(null, null, null, null, null, null, 0, 524287, 0L, false, false), str2));
                        }
                        arrayListA0z7.add(new 2IP(r56, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
                        arrayListA0z7.add(new C1834LHb(ady.A5t, EnumC4248MHx.SIZE_20, EnumC4250MHz.OUTLINE, 1js.A29, null, false));
                        2JV r6 = new 2JV(r43, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r13, (2JR) null, (5tT) null, (String) null, arrayListA0z7, false);
                        C1818LGk c1818LGk = new C1818LGk(r20);
                        ME3 me3 = ME3.A02;
                        c1818LGk.A01 = me3;
                        c1818LGk.A00 = MD5.A03;
                        Integer num4 = 0Rv.A00;
                        c1818LGk.A03 = num4;
                        C1818LGk c1818LGkA0V = c1818LGk.A0V(Fv4.A0Y(r6, r20));
                        c1818LGkA0V.A01 = me3;
                        c1818LGkA0V.A02 = new 2LP((1PS) null, (Function0) null, L8W.A03(nmu, 116));
                        if (str4 == null) {
                            str2 = str4;
                        } else if (str2 == null) {
                            str2 = "";
                        }
                        C1818LGk c1818LGkA0P = c1818LGkA0V.A0P(str2);
                        c1818LGkA0P.A00 = MD5.A02;
                        r9.A00(c1818LGkA0P.A0D(callerContext));
                        if ((18l.A09(context).uiMode & 48) == 32) {
                            str5 = c2441Lc8.A09;
                            if (str5 == null) {
                                str5 = c2441Lc8.A08;
                                if (str5 != null) {
                                }
                            }
                            r9.A00(new LHT(null, EnumC4112MCh.A02, num4, 1, false));
                            if (xju != null) {
                                XJU xju2 = xju;
                                strA0I3 = Fv5.A0y(r74, xju2.A01, xju2.A00, 2132040714);
                            } else {
                                strA0I3 = 2ZT.A0I(r74, 2132040713);
                            }
                            LH0 lh0 = new LH0(r20);
                            lh0.A04 = true;
                            lh0.A03 = 4HX.A1X(r17);
                            lh0.A00 = iIP.A02;
                            lh0.A0P(strA0I3);
                            lh0.A0L(r29, 2.0f);
                            LGM lgmA0C = AbstractC5347Mmr.A0C(r20);
                            lgmA0C.A0X(strA0I3);
                            lh0.A01 = lgmA0C;
                            lh0.A02 = new 2LP((1PS) null, (Function0) null, L8W.A03(r17, 117));
                            r9.A00(lh0.A0D(callerContext));
                        } else {
                            str5 = c2441Lc8.A08;
                            if (str5 == null) {
                                str5 = c2441Lc8.A09;
                                if (str5 != null) {
                                }
                            }
                            r9.A00(new LHT(null, EnumC4112MCh.A02, num4, 1, false));
                            if (xju != null) {
                                XJU xju3 = xju;
                                strA0I3 = Fv5.A0y(r74, xju3.A01, xju3.A00, 2132040714);
                            } else {
                                strA0I3 = 2ZT.A0I(r74, 2132040713);
                            }
                            LH0 lh1 = new LH0(r20);
                            lh1.A04 = true;
                            lh1.A03 = 4HX.A1X(r17);
                            lh1.A00 = iIP.A02;
                            lh1.A0P(strA0I3);
                            lh1.A0L(r29, 2.0f);
                            LGM lgmA0C2 = AbstractC5347Mmr.A0C(r20);
                            lgmA0C2.A0X(strA0I3);
                            lh1.A01 = lgmA0C2;
                            lh1.A02 = new 2LP((1PS) null, (Function0) null, L8W.A03(r17, 117));
                            r9.A00(lh1.A0D(callerContext));
                        }
                        r9.A00(new FDSText(1js.A2C, (L78) L78.A00(L78.A00, 1S9.A06(2ZT.A0A(r74))).A0L(r13), 5Hc.A08, null, new C2496Ld7(null, null, 2Qs.A02, null, null, null, 0, 516095, 0L, false, false), A06(context, str5, L8U.A00(activityA00, r20, this, c2441Lc8, 29))));
                        r9.A00(new LHT(null, EnumC4112MCh.A02, num4, 1, false));
                        if (xju != null) {
                            XJU xju4 = xju;
                            strA0I3 = Fv5.A0y(r74, xju4.A01, xju4.A00, 2132040714);
                        } else {
                            strA0I3 = 2ZT.A0I(r74, 2132040713);
                        }
                        LH0 lh2 = new LH0(r20);
                        lh2.A04 = true;
                        lh2.A03 = 4HX.A1X(r17);
                        lh2.A00 = iIP.A02;
                        lh2.A0P(strA0I3);
                        lh2.A0L(r29, 2.0f);
                        LGM lgmA0C3 = AbstractC5347Mmr.A0C(r20);
                        lgmA0C3.A0X(strA0I3);
                        lh2.A01 = lgmA0C3;
                        lh2.A02 = new 2LP((1PS) null, (Function0) null, L8W.A03(r17, 117));
                        r9.A00(lh2.A0D(callerContext));
                    }
                    return new 2IP(r54, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, Fv3.A10(new 2IP(r25, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, r9.A00, false), r23), false);
                }
                r0 = A07(activityA00, fbUserSession, r46, wdg, 4HX.A1X(r17));
                r9.A00(r0);
                return new 2IP(r54, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, Fv3.A10(new 2IP(r25, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, r9.A00, false), r23), false);
            }
            z2 = true;
            if (iC7V != 4) {
                z3 = iC7V == 6;
            }
            z4 = this.A03;
            if (!z4) {
                if (iC7V == 7) {
                }
            }
            if (iC7V != 5) {
                if (iC7V == 6) {
                }
            }
            jA0C = 2ZT.A0C(r74, z ? 2132410450 : 2132410508);
            if (z) {
                jA06 = 2ZT.A0A(r74);
                num = 0Rv.A00;
            } else {
                jA06 = 2ZT.A06(r74);
                num = 0Rv.A01;
            }
            XWI xwi3 = (XWI) r5.get();
            str = this.A02.A04;
            csz.A0a(str);
            csz.A0q(fbUserSession, 0);
            csz.A0q(xwi3, 1);
            c3297Lqn = new C3297Lqn();
            c3297Lqn.A00 = fbUserSession;
            c3297Lqn.A01 = xwi3;
            c3297Lqn.A02 = str;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2441Lc8 = (C2441Lc8) r31.getValue();
            if (c2441Lc8 != null) {
                if (4HX.A1X(r32)) {
                    2JS r24 = 2JS.A04;
                    2JR r26 = 2JR.A03;
                    1Rt r19 = 2QL.A0Q(Fv7.A0W(Fv6.A0O(1Rt.A02, 2ZT.A0C(r74, 2132410381))), (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
                    ArrayList arrayListA0z8 = 001.A0z();
                    csz.A0n(r20);
                    C1821LGn c1821LGn2 = new C1821LGn(r20);
                    c1821LGn2.A00 = gZ6.A02;
                    LH3.A09(callerContext, c1821LGn2, arrayListA0z8);
                    return new 2IP(r19, (1S9) null, (1S9) null, (2JS) null, r24, r26, (5tT) null, (String) null, arrayListA0z8, false);
                }
                if (zBA3) {
                    if (r30.getValue() == null) {
                    }
                }
                r2 = 1Rt.A02;
                r1 = 1S9.A06(2ZT.A0C(r74, 2132410381));
                if (z5) {
                    1Rt r64 = 2QL.A0Q(Fv5.A0Q(2H1.A0k(r2, r1, 4HX.A0S(r74, 2132410408)), 100.0f), (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null);
                    r10 = 2JS.A04;
                    ArrayList arrayListA0z9 = 001.A0z();
                    if (A05() == 2132021601) {
                        jA0C2 = 2ZT.A02(r74);
                    } else {
                        jA0C2 = 2ZT.A0C(r74, 2132410429);
                    }
                    arrayListA0z9.add(new 2IP(2QL.A0R(AbstractC1601L6u.A0W(Fv6.A0M(2H1.A09(Fv5.A0b(r2, r74, 2132410691), 2ZT.A02(r74)), jA06), r74, 2132541579), r10), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                    if (z7) {
                        1Rt r211 = 2QL.A0R(Fv6.A0h(r2, 1S9.A06(jA0C2), 1S9.A06(2ZT.A0C(r74, 2132410411)), 2ZT.A0C(r74, 2132410440)), r10);
                        ArrayList arrayListA0z10 = 001.A0z();
                        Fv5.A1F(ANb.A00(0), ANe.A04, Fv5.A0R(Fv4.A0P(r2, 200.0f), 24.0f), arrayListA0z10, r74.Fzs(2J6.A0T()));
                        lhx2 = new 2IP(r211, (1S9) null, (1S9) null, (2JS) null, r10, (2JR) null, (5tT) null, (String) null, arrayListA0z10, false);
                    } else {
                        String strA0I4 = zBA3 ? 2ZT.A0I(r74, A05()) : 2ZT.A0I(r74, A05());
                        Integer num5 = 0Rv.A00;
                        lhx2 = new LHX(Layout.Alignment.ALIGN_CENTER, null, null, null, (L78) L78.A02(L78.A00, 1S9.A06(jA0C2), null, null, 1S9.A06(2ZT.A0C(r74, 2132410411)), null, 1S9.A06(2ZT.A0C(r74, 2132410440))).A0L(r10), null, C5078Mgb.A00(strA0I4, null, num5), null, MBF.ON_SURFACE, null, null, null, num5, num5, false, true);
                    }
                    arrayListA0z9.add(lhx2);
                    XWI xwi4 = (XWI) r5.get();
                    csz.A0n(fbUserSession);
                    csz.A0o(xwi4);
                    C3506LuA c3506LuA2 = new C3506LuA();
                    c3506LuA2.A00 = fbUserSession;
                    c3506LuA2.A01 = xwi4;
                    c3506LuA2.A02 = str;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z9.add(c3506LuA2);
                    arrayListA0z9.add(A08(activityA00, c3297Lqn, r20, r74, r17, r46, xju, ynn, (XWI) r5.get(), z2, z3, z4));
                    return new 2IP(r64, (1S9) null, (1S9) null, (2JS) null, r10, (2JR) null, (5tT) null, (String) null, arrayListA0z9, false);
                }
                r14 = 2QL.A0Q(Fv5.A0Q(2H1.A0k(r2, r1, 4HX.A0S(r74, z6 ? 2132410496 : 2132410470)), 100.0f), (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null);
                if (z6) {
                    r14 = AbstractC1601L6u.A0W(r14, r74, 2132541576);
                }
                r12 = 2JS.A04;
                arrayListA0z = 001.A0z();
                if (!z6) {
                    arrayListA0z.add(new 2IP(AbstractC1601L6u.A0W(Fv6.A0M(Fv4.A0S(r2, jA0C), jA06), r74, 2132541577), (1S9) null, (1S9) null, (2JS) null, r12, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                }
                if (z7) {
                    1Rt r35 = 2QL.A0R(Fv6.A0R(r2, 2ZT.A08(r74)), r12);
                    ArrayList arrayListA0z11 = 001.A0z();
                    ANb aNbA01 = ANb.A00(0);
                    ANe aNe2 = ANe.A04;
                    long jA0T2 = 2J6.A0T();
                    Fv5.A1F(aNbA01, aNe2, Fv6.A0J(Fv4.A0P(r2, 200.0f), z ? 24.0f : 20.0f), arrayListA0z11, r74.Fzs(jA0T2));
                    Fv5.A1F(ANb.A00(1), aNe2, ANS.A0P(2H1.A09(Fv4.A0P(r2, 250.0f), 2J6.A0W()), jA0T2), arrayListA0z11, r74.Fzs(jA0T2));
                    lhx = new 2IP(r35, (1S9) null, (1S9) null, (2JS) null, r12, (2JR) null, (5tT) null, (String) null, arrayListA0z11, false);
                } else {
                    if (zBA3) {
                        nvq = (NVQ) r30.getValue();
                        if (nvq != null) {
                            strA0I = 2ZT.A0I(r74, A04());
                        } else {
                            strA0I = 2ZT.A0I(r74, A04());
                        }
                        nvq2 = (NVQ) r30.getValue();
                        if (nvq2 != null) {
                            strA0I2 = 2ZT.A0I(r74, A03());
                        } else {
                            strA0I2 = 2ZT.A0I(r74, A03());
                        }
                    } else {
                        strA0I = 2ZT.A0I(r74, A04());
                        strA0I2 = 2ZT.A0I(r74, A03());
                    }
                    Integer num6 = 0Rv.A00;
                    lhx = new LHX(Layout.Alignment.ALIGN_CENTER, null, null, null, (L78) L78.A02(L78.A00, null, null, null, Fv6.A0y(r74), null, null).A0L(r12), new C5072MgU(strA0I2, null), C5078Mgb.A00(strA0I, null, num6), null, MBF.ON_SURFACE, null, null, null, num, num6, false, true);
                }
                arrayListA0z.add(lhx);
                if (!z2) {
                    arrayListA0z.add(r28);
                }
                if (!z3) {
                    arrayListA0z.add(c3297Lqn);
                }
                arrayListA0z.add(A08(activityA00, c3297Lqn, r20, r74, r17, r46, xju, ynn, (XWI) r5.get(), z2, z3, z4));
                return new 2IP(r14, (1S9) null, (1S9) null, (2JS) null, r12, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            }
            obj = r5.get();
            r3 = 1Rt.A02;
            fA0d = 7Bs.A0d();
            1Rt r55 = Fv5.A0Q(2QL.A0Q(r3, (1S9) null, fA0d, (Float) null, (Float) null), 100.0f);
            1Rz r27 = Fv3.A0a();
            1Rt r36 = 2H1.A08(2QL.A0Q(r3, (1S9) null, fA0d, (Float) null, (Float) null), 100.0f);
            L89 l89A01 = L89.A00(c2441Lc8, this, obj, 53);
            long jA08 = ANS.A07();
            r27.A00(AbstractC5327MmX.A01(r74, r36, l89A01, jA08, jA08));
            1Rt r212 = Fv6.A0h(2H1.A08(2QL.A0Q(r3, (1S9) null, (Float) null, ANR.A0i(), (Float) null), 100.0f), 1S9.A06(2ZT.A04(r74)), 1S9.A06(2ZT.A09(r74)), 2ZT.A08(r74));
            r9 = Fv3.A0a();
            if (4HX.A1X(r46)) {
                if (4HX.A1X(r57)) {
                    r0 = new 2IP(Fv6.A0N(2H1.A08(r3, 100.0f), 2ZT.A09(r74)), (1S9) null, (1S9) null, (2JS) null, 2JS.A04, 2JR.A03, (5tT) null, (String) null, Fv3.A10(AbstractC5347Mmr.A0G(r20).A0D(callerContext), Fv3.A0a()), false);
                } else {
                    NMU nmu2 = new NMU(5, r57, obj, ynn, r46, r61, this);
                    c2431Lbs = c2441Lc8.A03;
                    str2 = null;
                    if (c2431Lbs != null) {
                        str3 = c2431Lbs.A00;
                    } else {
                        str3 = null;
                    }
                    if (str3 != null) {
                        if (str3.equalsIgnoreCase("FACEBOOK")) {
                        }
                    }
                    if (c2431Lbs != null) {
                        str2 = c2431Lbs.A01;
                    }
                    2JS r15 = 2JS.A04;
                    1Rt r44 = Fv6.A0X(2H1.A08(r3, 100.0f), 2ZT.A0A(r74));
                    ArrayList arrayListA0z12 = 001.A0z();
                    arrayListA0z12.add(new 2IP(AbstractC1601L6u.A0W(Fv6.A0Q(2H1.A09(2H1.A0E(r3, 2ZT.A02(r74)), 2ZT.A02(r74)), 2ZT.A04(r74)), r74, i), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                    1Rt r58 = 2QL.A0Q(r3, (1S9) null, fA0d, (Float) null, (Float) null);
                    arrayListA0z2 = 001.A0z();
                    str4 = c2441Lc8.A05;
                    if (str4 != null) {
                        arrayListA0z2.add(new FDSText(1js.A2C, null, 5Hc.A06, null, new C2496Ld7(null, null, null, null, null, null, 0, 524287, 0L, false, false), str4));
                    }
                    if (str2 != null) {
                        arrayListA0z2.add(new FDSText(1js.A1h, (L78) AbstractC1610L7d.A07(L78.A00, Fv6.A0u(6)), 5Hc.A0M, null, new C2496Ld7(null, null, null, null, null, null, 0, 524287, 0L, false, false), str2));
                    }
                    arrayListA0z12.add(new 2IP(r58, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
                    arrayListA0z12.add(new C1834LHb(ady.A5t, EnumC4248MHx.SIZE_20, EnumC4250MHz.OUTLINE, 1js.A29, null, false));
                    2JV r7 = new 2JV(r44, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r15, (2JR) null, (5tT) null, (String) null, arrayListA0z12, false);
                    C1818LGk c1818LGk2 = new C1818LGk(r20);
                    ME3 me4 = ME3.A02;
                    c1818LGk2.A01 = me4;
                    c1818LGk2.A00 = MD5.A03;
                    Integer num7 = 0Rv.A00;
                    c1818LGk2.A03 = num7;
                    C1818LGk c1818LGkA0V2 = c1818LGk2.A0V(Fv4.A0Y(r7, r20));
                    c1818LGkA0V2.A01 = me4;
                    c1818LGkA0V2.A02 = new 2LP((1PS) null, (Function0) null, L8W.A03(nmu2, 116));
                    if (str4 == null) {
                        str2 = str4;
                    } else if (str2 == null) {
                        str2 = "";
                    }
                    C1818LGk c1818LGkA0P2 = c1818LGkA0V2.A0P(str2);
                    c1818LGkA0P2.A00 = MD5.A02;
                    r9.A00(c1818LGkA0P2.A0D(callerContext));
                    if ((18l.A09(context).uiMode & 48) == 32) {
                        str5 = c2441Lc8.A09;
                        if (str5 == null) {
                            str5 = c2441Lc8.A08;
                            if (str5 != null) {
                            }
                        }
                        r9.A00(new LHT(null, EnumC4112MCh.A02, num7, 1, false));
                        if (xju != null) {
                            XJU xju5 = xju;
                            strA0I3 = Fv5.A0y(r74, xju5.A01, xju5.A00, 2132040714);
                        } else {
                            strA0I3 = 2ZT.A0I(r74, 2132040713);
                        }
                        LH0 lh3 = new LH0(r20);
                        lh3.A04 = true;
                        lh3.A03 = 4HX.A1X(r17);
                        lh3.A00 = iIP.A02;
                        lh3.A0P(strA0I3);
                        lh3.A0L(r29, 2.0f);
                        LGM lgmA0C4 = AbstractC5347Mmr.A0C(r20);
                        lgmA0C4.A0X(strA0I3);
                        lh3.A01 = lgmA0C4;
                        lh3.A02 = new 2LP((1PS) null, (Function0) null, L8W.A03(r17, 117));
                        r9.A00(lh3.A0D(callerContext));
                    } else {
                        str5 = c2441Lc8.A08;
                        if (str5 == null) {
                            str5 = c2441Lc8.A09;
                            if (str5 != null) {
                            }
                        }
                        r9.A00(new LHT(null, EnumC4112MCh.A02, num7, 1, false));
                        if (xju != null) {
                            XJU xju6 = xju;
                            strA0I3 = Fv5.A0y(r74, xju6.A01, xju6.A00, 2132040714);
                        } else {
                            strA0I3 = 2ZT.A0I(r74, 2132040713);
                        }
                        LH0 lh4 = new LH0(r20);
                        lh4.A04 = true;
                        lh4.A03 = 4HX.A1X(r17);
                        lh4.A00 = iIP.A02;
                        lh4.A0P(strA0I3);
                        lh4.A0L(r29, 2.0f);
                        LGM lgmA0C5 = AbstractC5347Mmr.A0C(r20);
                        lgmA0C5.A0X(strA0I3);
                        lh4.A01 = lgmA0C5;
                        lh4.A02 = new 2LP((1PS) null, (Function0) null, L8W.A03(r17, 117));
                        r9.A00(lh4.A0D(callerContext));
                    }
                    r9.A00(new FDSText(1js.A2C, (L78) L78.A00(L78.A00, 1S9.A06(2ZT.A0A(r74))).A0L(r15), 5Hc.A08, null, new C2496Ld7(null, null, 2Qs.A02, null, null, null, 0, 516095, 0L, false, false), A06(context, str5, L8U.A00(activityA00, r20, this, c2441Lc8, 29))));
                    r9.A00(new LHT(null, EnumC4112MCh.A02, num7, 1, false));
                    if (xju != null) {
                        XJU xju7 = xju;
                        strA0I3 = Fv5.A0y(r74, xju7.A01, xju7.A00, 2132040714);
                    } else {
                        strA0I3 = 2ZT.A0I(r74, 2132040713);
                    }
                    LH0 lh5 = new LH0(r20);
                    lh5.A04 = true;
                    lh5.A03 = 4HX.A1X(r17);
                    lh5.A00 = iIP.A02;
                    lh5.A0P(strA0I3);
                    lh5.A0L(r29, 2.0f);
                    LGM lgmA0C6 = AbstractC5347Mmr.A0C(r20);
                    lgmA0C6.A0X(strA0I3);
                    lh5.A01 = lgmA0C6;
                    lh5.A02 = new 2LP((1PS) null, (Function0) null, L8W.A03(r17, 117));
                    r9.A00(lh5.A0D(callerContext));
                }
                return new 2IP(r55, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, Fv3.A10(new 2IP(r212, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, r9.A00, false), r27), false);
            }
            r0 = A07(activityA00, fbUserSession, r46, wdg, 4HX.A1X(r17));
            r9.A00(r0);
            return new 2IP(r55, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, Fv3.A10(new 2IP(r212, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, r9.A00, false), r27), false);
        } catch (Throwable th) {
            r74.A07();
            throw th;
        }
    }
}
