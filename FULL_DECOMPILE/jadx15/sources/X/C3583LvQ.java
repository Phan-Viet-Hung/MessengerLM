package X;

import android.text.BidiFormatter;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.UserKey;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LvQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3583LvQ extends 1NX {
    public static final float[] A0l = {2.55f, -2.83f};
    public float A00;
    public int A01;
    public long A02;
    public FbUserSession A03;
    public Vfr A04;
    public 1Jx A05;
    public Xf5 A06;
    public PM1 A07;
    public Uj3 A08;
    public U8U A09;
    public U6G A0A;
    public C4335MLg A0B;
    public C2439Lc0 A0C;
    public cO9 A0D;
    public MigColorScheme A0E;
    public 5TW A0F;
    public java.util.Map A0G;
    public Function0 A0H;
    public Function0 A0I;
    public Function0 A0J;
    public Function0 A0K;
    public Function1 A0L;
    public Function1 A0M;
    public Function1 A0N;
    public Function1 A0O;
    public Function1 A0P;
    public Function1 A0Q;
    public Function1 A0R;
    public Function1 A0S;
    public Function1 A0T;
    public Function1 A0U;
    public fum A0V;
    public fum A0W;
    public fum A0X;
    public Function3 A0Y;
    public Function3 A0Z;
    public Fuk A0a;
    public boolean A0b;
    public boolean A0c;
    public boolean A0d;
    public boolean A0e;
    public boolean A0f;
    public boolean A0g;
    public boolean A0h;
    public boolean A0i;
    public boolean A0j;
    public boolean A0k;

    public static final 37A A03(65P r15, MigColorScheme migColorScheme, Function0 function0) {
        1iX r3 = 1iX.A10;
        4Ib r4 = 4Ib.A03;
        String strA0I = 2ZT.A0I(r15, 2132020760);
        4eH r12 = 4eH.A04;
        return new 37A(r3, r4, new 2LP((1PS) null, (Function0) null, C6614NOl.A03(function0, 66)), (5nA) null, Fv6.A0V(1Rt.A02, 2J6.A07()), 3oJ.A00(migColorScheme), (5Dq) null, (5Dq) null, 2HT.A0J, r12, (BGy) null, migColorScheme, strA0I, true);
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0302  */
    /* JADX WARN: Code duplicated, block: B:134:0x0352  */
    /* JADX WARN: Code duplicated, block: B:170:0x048c  */
    /* JADX WARN: Code duplicated, block: B:18:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:202:0x056c  */
    /* JADX WARN: Code duplicated, block: B:229:0x06ed  */
    /* JADX WARN: Code duplicated, block: B:23:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:97:0x02a6  */
    public 1Jx render(2Gk r148) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        Lc5 lc5;
        C4335MLg c4335MLg;
        1Rt r0;
        MigColorScheme migColorScheme;
        2JS r50;
        CharSequence charSequence;
        String str;
        Function0 function0;
        boolean z7;
        CharSequence charSequence2;
        2IP r1;
        boolean z8;
        1Jx r5;
        2IM c3144LoK;
        Lc5 lc6;
        Function3 function3;
        TZM tzm;
        boolean z9;
        String strA12;
        C2402LbP c2402LbP = null;
        C5228Mk7 c5228Mk7 = null;
        csz.A0q(r148, 0);
        r148.A09(-1224629336, 0);
        try {
            1PX r99 = (1PX) C6566NMo.A05(r148, new Object[0], 160);
            r148.A07();
            r148.A09(-1224629335, 0);
            Fuk fuk = this.A0a;
            boolean zA1b = AbstractC1603L6w.A1b(r148, fuk);
            r148.A09(-1224629334, 0);
            C1629L7w c1629L7wA03 = C1629L7w.A03(this, 80);
            C2439Lc0 c2439Lc0 = this.A0C;
            String str2 = c2439Lc0.A02;
            FbUserSessionImpl fbUserSessionImpl = this.A03;
            boolean zA1V = 001.A1V(2nN.A00(r148, c1629L7wA03, NIB.A02(this, null, 40), new Object[]{str2, fbUserSessionImpl.A02, Boolean.valueOf(this.A0c), this.A0D}));
            r148.A07();
            r148.A09(-1224629333, 0);
            Function1 function1A02 = C6614NOl.A02(r148, this, 70);
            r148.A09(-1224629332, 0);
            Function1 function1A03 = C6614NOl.A02(r148, this, 71);
            5TW r6 = this.A0F;
            r148.A09(-1224629331, 0);
            UserKey userKey = (UserKey) C1629L7w.A01(r148, this, new Object[]{str2}, 79);
            r148.A07();
            boolean zE72 = r6.E72(fbUserSessionImpl, userKey);
            csz.A0q(str2, 0);
            Long lA1T = Skh.A1T(str2, 10);
            if (this.A0f) {
                z = lA1T != null;
            }
            C4335MLg c4335MLg2 = this.A0B;
            if (c4335MLg2 != null) {
                z2 = c4335MLg2.A00 != MC0.COMPLETE;
            }
            r148.A09(-1224629330, 0);
            C2439Lc0 c2439Lc1 = (C2439Lc0) C1629L7w.A01(r148, this, new Object[]{str2}, 81);
            r148.A07();
            r148.A09(-1224629329, 0);
            C2439Lc0 c2439Lc2 = (C2439Lc0) 2Gp.A00(r148, C6569NMr.A03(c2439Lc1, this, 78), new Object[]{c2439Lc1, c2439Lc0.A06});
            r148.A07();
            if (z) {
                c2439Lc2 = c2439Lc0;
            }
            r148.A09(-1224629328, 0);
            List list = c2439Lc2.A06;
            List listA15 = Fv6.A15(r148, C1629L7w.A03(c2439Lc2, 83), new Object[]{list});
            if (!z) {
                listA15 = null;
            }
            int size = list.size();
            r148.A09(-1224629327, 0);
            Function1 function1A01 = C6616NOn.A01(r148, c2439Lc2, this, 53);
            r148.A09(691196327, 0);
            2Vu r35 = Fv5.A0I(r148, L75.A04(4), new Object[]{str2, listA15});
            r148.A09(691196328, 0);
            2Vu r36 = C6566NMo.A04(r148, new Object[]{str2, listA15}, 166);
            boolean z10 = this.A0h;
            int i3 = 18l.A09(r148.A0D.A0B).screenWidthDp;
            if (z10) {
                i = i3 - 68;
                if (i < 0) {
                    i = 0;
                } else if (i > 380) {
                    i = 380;
                }
            } else {
                int i4 = (int) (i3 * 0.72875315f);
                i = i4;
                if (i4 < 0) {
                    i = 0;
                }
            }
            r148.A09(691196329, 0);
            int iA03 = Fv8.A03(r148, new L7X(r148, i, 12), new Object[]{Integer.valueOf(i)});
            int iMax = Math.max(c2439Lc0.A00, size);
            if (z || (this.A0i && z10)) {
                int[] iArr = AbstractC5014MfN.A02;
                if (iMax < 1) {
                    iMax = 1;
                } else if (iMax > 3) {
                    iMax = 3;
                }
                i2 = iArr[iMax - 1];
            } else {
                i2 = 12;
            }
            r148.A09(691196330, 0);
            2Vu r82 = C6566NMo.A03(r148, new Object[]{str2}, 165);
            r148.A09(691196331, 0);
            1PX r100 = (1PX) C6566NMo.A05(r148, new Object[0], 163);
            r148.A07();
            r148.A09(691196332, 0);
            1PX r102 = (1PX) C6566NMo.A05(r148, new Object[0], 164);
            r148.A07();
            r148.A09(691196333, 0);
            1PX r101 = (1PX) C6566NMo.A05(r148, new Object[0], 161);
            r148.A07();
            r148.A09(691196334, 0);
            2np r10 = C6566NMo.A02(r148, 162);
            r148.A09(691196335, 0);
            C4629MXd c4629MXd = (C4629MXd) C6566NMo.A05(r148, new Object[0], 169);
            r148.A07();
            r148.A09(691196336, 0);
            2np r51 = L75.A00(r148, 3);
            r148.A09(691196358, 0);
            2np r52 = L75.A00(r148, 0);
            r148.A09(691196359, 0);
            2np r49 = L75.A00(r148, 2);
            r148.A09(691196360, 0);
            Function1 function1A0r = Fv4.A0r(r148, new C6602NNz(r100, r102, r101, r10, r35, r82, this, c2439Lc2, function1A01, size, iA03, z2));
            r148.A09(691196361, 0);
            C4681MZi c4681MZi = (C4681MZi) L75.A02(r148, new Object[0], 5);
            r148.A07();
            r148.A09(691196362, 0);
            Function0 function0A11 = Fv3.A11(r148, C6569NMr.A03(function1A0r, this, 79));
            r148.A09(691196363, 0);
            Function1 function1A04 = C6614NOl.A02(r148, function0A11, 72);
            r148.A09(691196364, 0);
            boolean z11 = this.A0e;
            if (z11) {
                z3 = z2 ? false : true;
            }
            C5306Mm3 c5306Mm3A02 = AbstractC5183MiS.A02(r148, c4681MZi, 200L, function0A11, z3);
            r148.A07();
            r148.A09(691196365, 0);
            C1629L7w.A04(r148, r10, new Object[]{str2}, 76);
            r148.A07();
            r148.A09(691196366, 0);
            C6566NMo c6566NMoA07 = C6566NMo.A07(167);
            Object[] objArr = 1OA.A00;
            2Vu r60 = ANR.A0U(r148, c6566NMoA07, objArr);
            r148.A09(691196367, 0);
            2Vu r28 = 2Vk.A01(r148, C6566NMo.A07(168), objArr);
            r148.A07();
            boolean z12 = !z ? Fv7.A04(r35) < size : !(size == 0 || 4HX.A1X(r36));
            if (4HX.A1X(r60)) {
                z4 = z12 ? false : true;
            }
            r148.A09(691196389, 0);
            C6565NMn.A01(r148, this, new Object[]{Boolean.valueOf(z4)}, 12, z4);
            r148.A07();
            r148.A09(691196390, 0);
            2Vu r37 = ANR.A0U(r148, L75.A04(1), new Object[]{str2, r35.getValue()});
            if (!z2 && !z && 4HX.A1X(r60) && zA1b && !z12 && !4HX.A1X(r28)) {
                z5 = size > 0;
            }
            r148.A09(691196391, 0);
            2Vw.A00(r148, new C6540NLo(r49, r52, r51, r35, r37, this, c2439Lc2, c4629MXd, function1A0r, size, z5), new Object[]{str2, r35.getValue(), Boolean.valueOf(z5), r37.getValue()});
            r148.A07();
            boolean z13 = this.A0j;
            String str3 = z13 ? "👍" : "❤️";
            r148.A09(691196392, 0);
            Vll vll = (Vll) 2Gp.A00(r148, new C6508NKh(str3, 3), new Object[]{str3});
            r148.A07();
            r148.A09(691196393, 0);
            boolean z14 = z2;
            Function0 function0A12 = Fv3.A11(r148, new Vbp(r35, vll, this, c2439Lc2, str3, size, z14, z12));
            r148.A09(691196394, 0);
            csz.A0q(c4681MZi, 1);
            csz.A0q(function0A12, 3);
            r148.A09(-816943854, 0);
            try {
                2Vu r7 = 2Vk.A01(r148, C6566NMo.A07(147), objArr);
                r148.A07();
                r148.A09(-816943853, 0);
                Function1 function1A05 = 2Vi.A01(r148, new NOR(r7, function0A12, z11));
                r148.A07();
                r148.A09(-816943852, 0);
                Boolean boolValueOf = Boolean.valueOf(z11);
                C6565NMn.A01(r148, r7, new Object[]{boolValueOf}, 10, z11);
                r148.A07();
                r148.A09(-816943851, 0);
                try {
                    C5228Mk7 c5228Mk8 = (C5228Mk7) 2Gp.A00(r148, new NLK(1, function1A05, c4681MZi, 200L, r148, z11), new Object[]{c4681MZi, boolValueOf, function1A05, 200L});
                    r148.A07();
                    if (c5228Mk8 != null) {
                        c2402LbP = (C2402LbP) r7.getValue();
                        c5228Mk7 = c5228Mk8;
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    r148.A07();
                    int iA04 = size > 0 ? 1Zw.A04(Fv7.A04(r35), 0, size - 1) : 0;
                    int iA05 = Fv7.A04(r35);
                    Integer numValueOf = null;
                    if (size <= 0 || z12 || iA05 < 0) {
                        lc5 = null;
                    } else {
                        if (iA05 >= size) {
                            if (iA05 == size) {
                                iA05 = size - 1;
                            } else {
                                lc5 = null;
                            }
                        }
                        numValueOf = Integer.valueOf(iA05);
                        lc5 = (Lc5) list.get(numValueOf.intValue());
                    }
                    r148.A09(691196395, 0);
                    Function1 function1A06 = C6616NOn.A01(r148, lc5, this, 54);
                    r148.A09(691196396, 0);
                    Function0 function0A13 = Fv3.A11(r148, C6571NMt.A02(r28, lc5, this, 31));
                    if (lc5 == null || this.A0Z == null) {
                        function0A13 = null;
                    }
                    if (list.isEmpty() && !c2439Lc2.A07) {
                        return null;
                    }
                    Vd0 vd0 = new Vd0(r60, r35, this, function1A01, z2, z, z12);
                    r148.A09(691196397, 0);
                    boolean z15 = false;
                    Function1 function1A0r2 = Fv4.A0r(r148, new SYB(0, function1A01, r35, r60, this, z, z14));
                    if (c4335MLg2 == null || !z2) {
                        c4335MLg = null;
                    } else {
                        MC0 mc0 = c4335MLg2.A00;
                        Function0 function1 = c4335MLg2.A02;
                        Function0 function2 = c4335MLg2.A01;
                        boolean z16 = c4335MLg2.A07;
                        Function0 function4 = c4335MLg2.A03;
                        csz.A0q(mc0, 0);
                        csz.A0q(function1, 1);
                        AbstractC1602L6v.A19(2, 3, function1A0r2, function2, function4);
                        c4335MLg = new C4335MLg();
                        c4335MLg.A00 = mc0;
                        c4335MLg.A02 = function1;
                        c4335MLg.A04 = function1A0r2;
                        c4335MLg.A01 = function2;
                        c4335MLg.A07 = z16;
                        c4335MLg.A03 = function4;
                        c4335MLg.A05 = fuk;
                        c4335MLg.A06 = false;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                    20X r11 = 1Rt.A02;
                    long jA0G = 2J6.A0G();
                    1Rt r2 = 20Y.A0c(Fv6.A0X(r11, jA0G), false);
                    if (z2) {
                        r0 = 2H1.A0S(r2, Fv5.A0t());
                    } else {
                        C5228Mk7 c5228Mk9 = null;
                        if (z6) {
                            c5228Mk9 = c5228Mk7;
                        }
                        r0 = AbstractC5183MiS.A00(r2, c5228Mk9);
                    }
                    1Rt r131 = 2QR.A03(r0, vd0);
                    fum fumVar = this.A0V;
                    Vbd vbd = fumVar != null ? new Vbd(fumVar, lc5, 2, z12, z2) : null;
                    ArrayList arrayListA0z = 001.A0z();
                    if (z2) {
                        String str4 = c2439Lc0.A03;
                        if (c4335MLg2 != null) {
                            z9 = c4335MLg2.A06;
                        }
                        migColorScheme = this.A0E;
                        1Jx r12 = this.A05;
                        ArrayList arrayListA0z2 = 001.A0z();
                        if (z9 && str4 != null && (strA12 = 4HW.A12(str4)) != null && strA12.length() > 0) {
                            String strA0i = HqB.A0i(strA12);
                            String strA0J = 2ZT.A0J(r148, strA0i, 2132020885);
                            csz.A0p(strA0i);
                            int iA0V = QJX.A0V(strA0J, strA0i, 0, false);
                            SpannableStringBuilder spannableStringBuilderA0A = Fv3.A0A(strA0J);
                            if (iA0V >= 0) {
                                spannableStringBuilderA0A.setSpan(AbstractC1600L6t.A0J(1), iA0V, strA0i.length() + iA0V, 33);
                            }
                            arrayListA0z2.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, 2H1.A0L(r11, Fv6.A0u(4)), (2Qs) null, 2QN.A04, 2QF.A0B, (5Dq) null, 20V.A04, migColorScheme, (4Yd) null, (4Yc) null, spannableStringBuilderA0A, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                        }
                        r50 = 2JS.A04;
                        1Rt r84 = 2H1.A0C(r11, 2J6.A0B());
                        ArrayList arrayListA0z3 = 001.A0z();
                        arrayListA0z3.add(Fv6.A0k(1i4.A0U, 1zw.A05, 2QL.A0Q(Fv7.A0V(r11), (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null), 2HT.A0J, migColorScheme));
                        String strA0I = 2ZT.A0I(r148, 2132020886);
                        20V r62 = 20V.A03;
                        2QF r61 = 2QF.A0B;
                        Float fValueOf = Float.valueOf(1.0f);
                        charSequence = null;
                        str = null;
                        function0 = null;
                        arrayListA0z3.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, 2H1.A0I(2QL.A0Q(r11, (1S9) null, fValueOf, fValueOf, (Float) null), Fv6.A0u(9)), (2Qs) null, 2QN.A04, r61, (5Dq) null, r62, migColorScheme, (4Yd) null, (4Yc) null, strA0I, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false));
                        if (vbd != null) {
                            arrayListA0z3.add(A03(r148, migColorScheme, vbd));
                        }
                        if (r12 != null) {
                            arrayListA0z3.add(r12);
                        }
                        z7 = false;
                        arrayListA0z2.add(new 2JV(r84, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r50, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
                        charSequence2 = null;
                        r1 = new 2IP(r11, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
                        z15 = true;
                    } else {
                        migColorScheme = this.A0E;
                        Vfr vfr = this.A04;
                        Function0 function5 = this.A0H;
                        boolean z17 = this.A0k;
                        U6G u6g = this.A0A;
                        Function1 function6 = null;
                        if (this.A0L != null) {
                            function6 = function1A02;
                        }
                        Function1 function7 = null;
                        if (this.A0N != null) {
                            function7 = function1A03;
                        }
                        aca acaVar = lc5 != null ? lc5.A00 : null;
                        int i5 = this.A01;
                        1Jx r3 = this.A05;
                        r50 = 2JS.A04;
                        ArrayList arrayListA0z4 = 001.A0z();
                        1Rt r4 = Fv7.A0U(r11);
                        Float fValueOf2 = Float.valueOf(0.0f);
                        1Rt r8 = 2QL.A0Q(r4, (1S9) null, (Float) null, fValueOf2, (Float) null);
                        String str5 = c2439Lc2.A03;
                        1Rt r9 = r8.A00(Us9.A00(r148, u6g, str5, zE72, 001.A1T(function6)));
                        if (function6 != null) {
                            r9 = 20Y.A0T(r9, function6);
                        }
                        arrayListA0z4.add(new 2IM(r9, (2JS) null, (2JR) null, new Vcg(fbUserSessionImpl, c2439Lc2, migColorScheme, i5, 0, z17, zE72)));
                        2JR r126 = 2JR.A08;
                        Float fValueOf3 = Float.valueOf(1.0f);
                        1Rt r120 = 2H1.A0I(2QL.A0Q(r11, (1S9) null, fValueOf3, (Float) null, (Float) null), Fv5.A0l());
                        ArrayList arrayListA0z5 = 001.A0z();
                        2JS r89 = 2JS.A03;
                        1Rt r13 = 2QL.A0Q(r11, (1S9) null, (Float) null, fValueOf3, (Float) null);
                        if (function7 != null) {
                            r13 = 20Y.A0T(r13, function7);
                        }
                        ArrayList arrayListA0z6 = 001.A0z();
                        20V r63 = 20V.A03;
                        2QF r64 = 2QF.A0B;
                        1Rt r57 = 2QL.A0Q(r11, (1S9) null, (Float) null, fValueOf3, (Float) null);
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                        5dD r55 = 1VA.A03;
                        2QN r59 = 2QN.A04;
                        charSequence = null;
                        str = null;
                        function0 = null;
                        arrayListA0z6.add(new 2QO(alignment, truncateAt, r55, (5nA) null, r57, (2Qs) null, r59, r64, (5Dq) null, r63, migColorScheme, (4Yd) null, (4Yc) null, str5, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                        Long l = c2439Lc2.A01;
                        if (l != null) {
                            long jLongValue = l.longValue() * 1000;
                            long jA06 = 18n.A06(function5);
                            arrayListA0z6.add(new 2QO(alignment, truncateAt, r55, (5nA) null, 2QL.A0Q(Fv6.A0V(r11, 2J6.A08()), (1S9) null, (Float) null, fValueOf2, (Float) null), (2Qs) null, r59, 2QF.A0D, (5Dq) null, 20V.A0A, migColorScheme, (4Yd) null, (4Yc) null, UPP.A00(vfr, r148, jLongValue, jA06, false), (CharSequence) null, UPP.A00(vfr, r148, jLongValue, jA06, true), 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false));
                        }
                        z7 = false;
                        arrayListA0z5.add(new 2JV(r13, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r89, (2JR) null, (5tT) null, (String) null, arrayListA0z6, false));
                        1Rt r53 = 2QL.A0Q(r11, (1S9) null, (Float) null, fValueOf2, (Float) null);
                        ArrayList arrayListA0z7 = 001.A0z();
                        if (acaVar != null) {
                            arrayListA0z7.add(new Tk2(2QL.A0Q(Fv6.A0V(r11, 2J6.A08()), (1S9) null, (Float) null, fValueOf2, (Float) null), acaVar, migColorScheme, function0A13, 32, 20, false, false));
                        }
                        if (vbd != null) {
                            arrayListA0z7.add(A03(r148, migColorScheme, vbd));
                        }
                        if (r3 != null) {
                            arrayListA0z7.add(r3);
                        }
                        charSequence2 = null;
                        arrayListA0z5.add(new 2JV(r53, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r50, (2JR) null, (5tT) null, (String) null, arrayListA0z7, false));
                        arrayListA0z4.add(new 2JV(r120, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r50, r126, (5tT) null, (String) null, arrayListA0z5, false));
                        r1 = new 2JV(r11, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r50, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false);
                    }
                    arrayListA0z.add(r1);
                    Function0 function8 = this.A0I;
                    boolean z18 = this.A0i;
                    Integer num = (Integer) r82.getValue();
                    boolean z19 = this.A0g;
                    if (!z15) {
                        boolean z20 = this.A0d;
                        boolean zA1X = 4HX.A1X(r28);
                        boolean zA1X2 = 4HX.A1X(r37);
                        boolean zA1X3 = 4HX.A1X(r36);
                        if (zA1b && z20 && !zA1X && !zA1X2) {
                            z8 = zA1X3 ? false : true;
                        }
                    }
                    NLK nlk = new NLK(3, r28, r37, r36, this, z15);
                    NLK nlk2 = new NLK(4, r28, r37, r36, this, z15);
                    Uj3 uj3 = this.A08;
                    Function1 function9 = this.A0U;
                    Function1 function10 = null;
                    if (!z15) {
                        function10 = function9;
                    }
                    C6614NOl c6614NOlA03 = C6614NOl.A03(r35, 68);
                    C6604NOb c6604NOb = new C6604NOb(2, this, z15);
                    C1629L7w c1629L7wA04 = C1629L7w.A03(this, 78);
                    C6614NOl c6614NOlA04 = C6614NOl.A03(r36, 69);
                    long j = this.A02;
                    float f = this.A00;
                    if (numValueOf == null || (lc6 = (Lc5) QJb.A13(list, numValueOf.intValue())) == null || (function3 = this.A0Y) == null || (tzm = (TZM) function3.invoke(lc6.A05, numValueOf, c2439Lc2)) == null) {
                        r5 = null;
                    } else {
                        String strA0b = 0SF.A0b("cf_snap_vpv_", tzm.A01);
                        r5 = tzm.A00;
                        AjZ.A00(r5, strA0b);
                    }
                    if (!z || lA1T == null || z12) {
                        C2439Lc0 c2439Lc3 = c2439Lc2;
                        String str6 = c2439Lc3.A02;
                        String strA00 = MRL.A00(c2439Lc2);
                        int iA0C = z12 ? 1 : AbstractC1600L6t.A0C(c2439Lc3.A06, iA04);
                        boolean z21 = z10 && (z18 || z12);
                        NOC noc = new NOC(fbUserSessionImpl, r5, r99, r100, r101, r102, r148, c5306Mm3A02, c4335MLg, c2439Lc2, c4629MXd, migColorScheme, num, lA1T, function8, function1A04, i, iA04, z18, z10, z12, z);
                        18n.A1B(str6, strA00, fbUserSessionImpl, migColorScheme);
                        c3144LoK = new C3144LoK();
                        c3144LoK.A07 = str6;
                        c3144LoK.A08 = strA00;
                        c3144LoK.A04 = fbUserSessionImpl;
                        c3144LoK.A06 = migColorScheme;
                        c3144LoK.A03 = i;
                        c3144LoK.A01 = i2;
                        c3144LoK.A00 = 12;
                        c3144LoK.A02 = iA0C;
                        c3144LoK.A0B = z21;
                        c3144LoK.A0A = true;
                        c3144LoK.A05 = c4335MLg;
                        c3144LoK.A09 = noc;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } else {
                        long jLongValue2 = lA1T.longValue();
                        C6614NOl c6614NOlA05 = C6614NOl.A03(function10, 65);
                        csz.A0q(uj3, 16);
                        c3144LoK = new C3191Lp5();
                        c3144LoK.A0B = c2439Lc2;
                        c3144LoK.A05 = jLongValue2;
                        c3144LoK.A07 = fbUserSessionImpl;
                        c3144LoK.A0C = migColorScheme;
                        c3144LoK.A04 = i;
                        c3144LoK.A02 = i2;
                        c3144LoK.A01 = 12;
                        c3144LoK.A03 = iA04;
                        c3144LoK.A0M = z8;
                        c3144LoK.A0D = nlk;
                        c3144LoK.A0E = nlk2;
                        c3144LoK.A09 = c4681MZi;
                        c3144LoK.A0L = z11;
                        c3144LoK.A0N = z10;
                        c3144LoK.A0A = c4335MLg;
                        c3144LoK.A0O = z18;
                        c3144LoK.A08 = uj3;
                        c3144LoK.A0K = z19;
                        c3144LoK.A0I = c6614NOlA05;
                        c3144LoK.A06 = j;
                        c3144LoK.A00 = f;
                        c3144LoK.A0H = c6614NOlA03;
                        c3144LoK.A0J = c6604NOb;
                        c3144LoK.A0F = c1629L7wA04;
                        c3144LoK.A0G = c6614NOlA04;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        if (r5 != null) {
                            c3144LoK = new 2IM(20Y.A0c(2QL.A0R(r11, r50), false), (2JS) null, (2JR) null, C6616NOn.A02(r5, c3144LoK, 51));
                        }
                    }
                    arrayListA0z.add(c3144LoK);
                    if (z15) {
                        if (c4335MLg2 != null) {
                            String strA01 = MRL.A00(c2439Lc2);
                            csz.A0q(strA01, 0);
                            C2754Li2 c2754Li2 = new C2754Li2();
                            c2754Li2.A02 = strA01;
                            c2754Li2.A00 = c4335MLg2;
                            c2754Li2.A01 = migColorScheme;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c2754Li2);
                        }
                    } else if (z12) {
                        if (zA1V) {
                            PM1 pm1 = this.A07;
                            Function1 function11 = this.A0S;
                            Function1 function12 = null;
                            if (this.A0X != null) {
                                function12 = function1A06;
                            }
                            U8U u8u = this.A09;
                            C4921Mdq c4921Mdq = C3621Lw2.A0q;
                            String str7 = c2439Lc2.A03;
                            arrayListA0z.add(new C3621Lw2(fbUserSessionImpl, ANS.A0P(r11, 2J6.A0d(12)), 20V.A0A, null, migColorScheme, AbstractC5251Mkd.A03(r148, str7), AbstractC5251Mkd.A00(r148, str7), null, null, 2ZT.A0I(r148, 2132020952), charSequence2, null, "", null, null, charSequence, str, null, function0, null, null, new Skl(105), null, null, null, null, null, null, null, null, null, function12, new NP9(1, c2439Lc2, pm1, fbUserSessionImpl, function11, r148, u8u), null, 40, 0, false, false, false, false, false, false, true, true, false, z7, true, true, true, true, false));
                        }
                    } else if (lc5 != null) {
                        PM1 pm2 = this.A07;
                        Xf5 xf5 = this.A06;
                        boolean z22 = this.A0b;
                        Vll vll2 = (Vll) this.A0G.get(lc5.A06);
                        C6616NOn c6616NOnA02 = C6616NOn.A02(lc5, this, 52);
                        Function1 function13 = this.A0S;
                        Function1 function14 = this.A0R;
                        Function1 function15 = this.A0Q;
                        Function1 function16 = this.A0P;
                        Function0 function17 = this.A0K;
                        Function1 function18 = this.A0O;
                        Function1 function19 = null;
                        if (this.A0X != null) {
                            function19 = function1A06;
                        }
                        U8U u8u2 = this.A09;
                        C6614NOl c6614NOlA06 = C6614NOl.A03(r37, 67);
                        String str8 = c2439Lc2.A03;
                        CharSequence charSequenceA02 = AbstractC5251Mkd.A02(r148, 0Rv.A01, str8);
                        String strA0J2 = 2ZT.A0J(r148, BidiFormatter.getInstance().unicodeWrap(QJX.A0q(str8, str8, ' ')), 2132020951);
                        SpannableStringBuilder spannableStringBuilderA00 = AbstractC5251Mkd.A00(r148, str8);
                        String strA0I2 = 2ZT.A0I(r148, 2132020927);
                        String strA0I3 = 2ZT.A0I(r148, 2132020952);
                        1Rt r54 = zA1V ? ANS.A0P(r11, 2J6.A0E()) : AbstractC1603L6w.A0I(2QL.A06(r11), jA0G);
                        C4921Mdq c4921Mdq2 = C3621Lw2.A0q;
                        arrayListA0z.add(new C3621Lw2(fbUserSessionImpl, r54, 20V.A0A, vll2, migColorScheme, strA0J2, spannableStringBuilderA00, null, strA0I2, strA0I3, charSequence2, null, "", null, null, charSequence, str, null, function0, L7M.A00(lc5, function14, function15, c6614NOlA06, 18), C1629L7w.A03(c6614NOlA06, 74), new Skl(105), new Vby(2, vll2, xf5, function18, c2439Lc2, c6616NOnA02, function16, fbUserSessionImpl, lc5, vll), null, null, null, null, null, null, null, null, function19, new VdJ(0, fbUserSessionImpl, r148, pm2, u8u2, lc5, c2439Lc2, function13), new VdM(fbUserSessionImpl, xf5, lc5, c2439Lc2, migColorScheme, charSequenceA02, function17, c6614NOlA06, function16, c6616NOnA02, z13, z22), 40, 0, false, z13, z22, true, false, false, true, true, false, true, zA1V, true, true, false, false));
                    }
                    C2402LbP c2402LbP2 = null;
                    if (z6) {
                        c2402LbP2 = c2402LbP;
                    }
                    arrayListA0z.add(new C3230Lpi(vll, c2402LbP2));
                    return new 2IP(r131, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                } catch (Throwable th) {
                    r148.A07();
                    throw th;
                }
            } catch (Throwable th2) {
                r148.A07();
                throw th2;
            }
        } catch (Throwable th3) {
            r148.A07();
            throw th3;
        }
    }
}
