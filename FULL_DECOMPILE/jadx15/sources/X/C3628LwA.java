package X;

import android.graphics.drawable.PaintDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LwA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3628LwA extends 1NX {
    public FbUserSession A00;
    public EnumC4119MCo A01;
    public MigColorScheme A02;
    public String A03;
    public String A04;
    public String A05;
    public List A06;
    public List A07;
    public Locale A08;
    public Function0 A09;
    public Function0 A0A;
    public Function0 A0B;
    public Function0 A0C;
    public Function0 A0D;
    public Function1 A0E;
    public Function1 A0F;
    public Function1 A0G;
    public Function1 A0H;
    public Function1 A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;

    private final 2IP A03(65P r35, String str, Function1 function1, Function1 function2, boolean z) {
        FbUserSession fbUserSession;
        2JS r28 = 2JS.A04;
        1Rt r3 = 1Rt.A02;
        if (z) {
            r3 = Fv4.A0U(r3, 1gz.A06, this.A02);
        }
        1Rt r24 = 20Y.A0T(2QL.A0Q(2QL.A01(r3), (1S9) null, (Float) null, ANR.A0i(), (Float) null), function2);
        ArrayList arrayListA0z = 001.A0z();
        EnumC4119MCo enumC4119MCo = this.A01;
        if (enumC4119MCo != null && (fbUserSession = this.A00) != null) {
            EnumEntries enumEntries = EnumC4119MCo.A00;
            ArrayList arrayListA02 = 39B.A02(enumEntries);
            Iterator it = enumEntries.iterator();
            while (it.hasNext()) {
                arrayListA02.add(2ZT.A0I(r35, ((EnumC4119MCo) it.next()).labelRes));
            }
            ImmutableList immutableListA00 = AbstractC4485MRk.A00(arrayListA02);
            arrayListA0z.add(new AU1(fbUserSession, (1Pz) null, 2QL.A01(r3), 2As.A04, (7HL) null, this.A02, ARd.A03, new C5796Mvg(function1, 1), immutableListA00, enumC4119MCo.ordinal(), true, false, false, false, false, false, false));
        }
        if (this.A0P) {
            1Rt r7 = 2H1.A0S(2QL.A01(r3), Fv6.A0u(6));
            ArrayList arrayListA0z2 = 001.A0z();
            arrayListA0z2.add(new C3553Luw(null, new 2LP((1PS) null, (Function0) null, L8W.A03(this, 93)), new 2LP((1PS) null, (Function0) null, L8W.A03(this, 92)), 4OB.A0B, this.A02, str, 2ZT.A0I(r35, 2132040525), 6, this.A0O));
            arrayListA0z.add(new 2IP(r7, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        }
        return new 2IP(r24, (1S9) null, (1S9) null, (2JS) null, r28, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    public static final 2JV A04(C3628LwA c3628LwA) {
        return new 2JV(Fv4.A0U(Fv5.A0U(2QL.A01(1Rt.A02), 1), 1gz.A0A, c3628LwA.A02), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
    }

    private final void A05(8ek r9, C2444LcB c2444LcB) {
        8el.A04(r9.A01, 0SF.A0b("divider_", c2444LcB.A0E), new G08(L8W.A03(this, 91), r9, 6), new Object[]{this.A02}, -1.0f, false);
    }

    private final void A06(8ek r18, C2444LcB c2444LcB) {
        String str = this.A04;
        String str2 = c2444LcB.A0E;
        boolean zAreEqual = csz.areEqual(str, str2);
        8el.A04(r18.A01, 0SF.A0b("match_", str2), new G08(new L7L(4, this, c2444LcB, zAreEqual), r18, 6), new Object[]{c2444LcB, Boolean.valueOf(zAreEqual), this.A02, this.A08, Boolean.valueOf(this.A0J), Boolean.valueOf(this.A0Q), Boolean.valueOf(this.A0L)}, -1.0f, false);
    }

    private final void A07(8ek r44, CharSequence charSequence, String str, Function1 function1) {
        String strA0J = 002.A0J(charSequence, "_", 001.A0w("section_header_", str));
        20X r3 = 1Rt.A02;
        1Rt r33 = 20Y.A0T(r3, function1);
        ArrayList arrayListA0z = 001.A0z();
        20V r13 = 20V.A03;
        2QF r11 = 2QF.A0D;
        MigColorScheme migColorScheme = this.A02;
        1Rt r8 = 2H1.A0u(2QL.A01(r3), Fv6.A0u(30), Fv5.A0m(), Fv5.A0u());
        arrayListA0z.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, r8, (2Qs) null, 2QN.A04, r11, (5Dq) null, r13, migColorScheme, (4Yd) null, (4Yc) null, charSequence, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
        8ek.A02(new 2IP(r33, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false), r44, strA0J);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:101:0x036e  */
    /* JADX WARN: Code duplicated, block: B:102:0x0370  */
    /* JADX WARN: Code duplicated, block: B:104:0x0376  */
    /* JADX WARN: Code duplicated, block: B:107:0x0390  */
    /* JADX WARN: Code duplicated, block: B:109:0x0398  */
    /* JADX WARN: Code duplicated, block: B:111:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:113:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:115:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:116:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:118:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:119:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:122:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:125:0x0403  */
    /* JADX WARN: Code duplicated, block: B:127:0x040b  */
    /* JADX WARN: Code duplicated, block: B:130:0x0429  */
    /* JADX WARN: Code duplicated, block: B:132:0x0431  */
    /* JADX WARN: Code duplicated, block: B:134:0x043c  */
    /* JADX WARN: Code duplicated, block: B:136:0x0442  */
    /* JADX WARN: Code duplicated, block: B:139:0x0449 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:140:0x044b  */
    /* JADX WARN: Code duplicated, block: B:143:0x0456  */
    /* JADX WARN: Code duplicated, block: B:145:0x045e  */
    /* JADX WARN: Code duplicated, block: B:147:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:14:0x005c A[EDGE_INSN: B:14:0x005c->B:15:0x005d BREAK  A[LOOP:0: B:28:0x0091->B:230:?]] */
    /* JADX WARN: Code duplicated, block: B:153:0x053b  */
    /* JADX WARN: Code duplicated, block: B:156:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:159:0x05a6  */
    /* JADX WARN: Code duplicated, block: B:164:0x05b1  */
    /* JADX WARN: Code duplicated, block: B:167:0x05b6  */
    /* JADX WARN: Code duplicated, block: B:170:0x05c0  */
    /* JADX WARN: Code duplicated, block: B:175:0x05d6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:178:0x05dd  */
    /* JADX WARN: Code duplicated, block: B:180:0x05e0  */
    /* JADX WARN: Code duplicated, block: B:182:0x05e3  */
    /* JADX WARN: Code duplicated, block: B:185:0x05e8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:190:0x05f1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:191:0x05f3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:192:0x05f5  */
    /* JADX WARN: Code duplicated, block: B:194:0x05fe  */
    /* JADX WARN: Code duplicated, block: B:197:0x0609 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:198:0x060b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:199:0x060d  */
    /* JADX WARN: Code duplicated, block: B:202:0x065f  */
    /* JADX WARN: Code duplicated, block: B:203:0x0666  */
    /* JADX WARN: Code duplicated, block: B:204:0x0668 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:205:0x066a  */
    /* JADX WARN: Code duplicated, block: B:206:0x0671 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:207:0x0673  */
    /* JADX WARN: Code duplicated, block: B:208:0x067a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:209:0x067c  */
    /* JADX WARN: Code duplicated, block: B:210:0x0680 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:211:0x0682 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:212:0x0684  */
    /* JADX WARN: Code duplicated, block: B:213:0x0689  */
    /* JADX WARN: Code duplicated, block: B:215:0x0690  */
    /* JADX WARN: Code duplicated, block: B:216:0x0695  */
    /* JADX WARN: Code duplicated, block: B:219:0x069e  */
    /* JADX WARN: Code duplicated, block: B:221:0x06a4  */
    /* JADX WARN: Code duplicated, block: B:222:0x06a7  */
    /* JADX WARN: Code duplicated, block: B:235:0x04cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:238:0x04cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:240:0x04cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:244:0x06a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:247:0x04cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:250:0x04cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x0124  */
    /* JADX WARN: Code duplicated, block: B:57:0x0134  */
    /* JADX WARN: Code duplicated, block: B:59:0x0138 A[PHI: r27
      0x0138: PHI (r27v1 boolean) = (r27v0 boolean), (r27v7 boolean) binds: [B:56:0x0132, B:58:0x0136] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:61:0x013e A[PHI: r27
      0x013e: PHI (r27v6 boolean) = (r27v1 boolean), (r27v7 boolean) binds: [B:60:0x013c, B:58:0x0136] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:65:0x014f  */
    /* JADX WARN: Code duplicated, block: B:69:0x0177  */
    /* JADX WARN: Code duplicated, block: B:72:0x018b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:76:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:78:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:80:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:83:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:86:0x0213  */
    /* JADX WARN: Code duplicated, block: B:88:0x0232  */
    /* JADX WARN: Code duplicated, block: B:92:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:95:0x0327 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:99:0x0347  */
    /* JADX WARN: Instruction removed from duplicated block: B:180:0x05e0, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:78:0x01ea, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:86:0x0213, please report this as an issue */
    public 1Jx render(2Gk r100) throws 0S4, 0Up {
        boolean z;
        boolean z2;
        C2444LcB c2444LcB;
        boolean z3;
        Function1 function1A02;
        Function1 function1A03;
        EnumC4119MCo enumC4119MCo;
        int i;
        int i2;
        EnumC4119MCo enumC4119MCo2;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        String str;
        2JS r83;
        boolean z8;
        1Rt r0;
        1Rt r89;
        ArrayList arrayListA0z;
        1Rt r33;
        long jA07;
        1PS r1;
        XTE xte;
        boolean z9;
        boolean z10;
        Integer num;
        8ek r3;
        boolean z11;
        int i3;
        int i4;
        C2453LcK c2453LcK;
        8el r8;
        boolean zA1W;
        U9P u9p;
        boolean z12;
        String str2;
        C2453LcK c2453LcK2;
        boolean z13;
        C5792Mvc c5792Mvc;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        int i5;
        Iterator it;
        Object next;
        int i6;
        int i7;
        List list;
        int i8;
        int i9;
        C2444LcB c2444LcB2;
        int i10;
        int i11;
        C2444LcB c2444LcB3;
        1Rt r11;
        boolean z18;
        8f0 aNi;
        2QH r2;
        int iA00;
        Object next2;
        csz.A0q(r100, 0);
        r100.A09(760644272, 0);
        try {
            List list2 = this.A06;
            String str3 = this.A03;
            02y r4 = (02y) C1617L7k.A01(r100, this, new Object[]{list2, str3}, 96);
            r100.A07();
            List list3 = (List) r4.first;
            List list4 = (List) r4.second;
            r100.A09(760644273, 0);
            U6T u6t = (U6T) C1617L7k.A01(r100, this, new Object[]{list2}, 97);
            r100.A07();
            C2449LcG c2449LcGA00 = AbstractC5299Mlt.A00(u6t);
            if (!this.A0Q || u6t != U6T.A02) {
                z = false;
                break;
            }
            List list5 = this.A07;
            if (!(list5 instanceof Collection) || !list5.isEmpty()) {
                Iterator it2 = list5.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z = false;
                        break;
                    }
                    C2453LcK c2453LcK3 = (C2453LcK) it2.next();
                    if (AbstractC5298Mls.A02(this.A02, c2453LcK3.A04, c2453LcK3.A05) != null) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
                break;
            }
            if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                Iterator it3 = list4.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        z2 = false;
                        break;
                    }
                    if (!AbstractC5299Mlt.A00(((C2444LcB) it3.next()).A02).A02) {
                        z2 = true;
                        break;
                    }
                }
            } else {
                z2 = false;
                break;
            }
            r100.A09(760644274, 0);
            List listA13 = Fv7.A13(r100, new C1643L8k(8, list4, this, r100, z2), new Object[]{list4, this.A08, Boolean.valueOf(z2)});
            r100.A09(760644275, 0);
            List list6 = this.A07;
            List listA14 = Fv7.A13(r100, C1617L7k.A04(this, 99), new Object[]{list6, str3});
            String str4 = this.A04;
            if (str4 != null) {
                Iterator it4 = list2.iterator();
                do {
                    if (!it4.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it4.next();
                } while (!csz.areEqual(((C2444LcB) next2).A0E, str4));
                c2444LcB = (C2444LcB) next2;
                z3 = true;
                if (c2444LcB == null) {
                }
                r100.A09(760644276, 0);
                function1A02 = L8W.A02(r100, this, 95);
                r100.A09(760644277, 0);
                function1A03 = L8W.A02(r100, this, 96);
                enumC4119MCo = this.A01;
                if (enumC4119MCo != null) {
                    i = 2132040518;
                    i2 = 2132040519;
                } else {
                    i = c2449LcGA00.A00;
                    i2 = c2449LcGA00.A01;
                }
                enumC4119MCo2 = EnumC4119MCo.TEAMS;
                z4 = false;
                if (enumC4119MCo != enumC4119MCo2) {
                    z5 = true;
                    if (this.A00 == null) {
                        z5 = false;
                        z6 = false;
                        if (this.A0P) {
                        }
                    }
                    r100.A09(760644278, 0);
                    z7 = this.A0O;
                    str = (String) C1617L7k.A01(r100, this, new Object[]{Boolean.valueOf(z7)}, 98);
                    r100.A07();
                    r83 = 2JS.A04;
                    z8 = this.A0P;
                    r0 = 1Rt.A02;
                    if (z8) {
                        r0 = 2H1.A08(r0, 100.0f);
                    }
                    r89 = L8W.A00(2H1.A03(r0, 100.0f), this, 94);
                    arrayListA0z = 001.A0z();
                    if (z6) {
                        arrayListA0z.add(A03(r100, str, function1A03, function1A02, z5));
                    }
                    r33 = 2QL.A0Q(r0, (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null);
                    jA07 = ANS.A07();
                    r1 = r100.A0D;
                    04s r5 = r1.A03.A01;
                    xte = r5.A06;
                    z9 = r5.A0O;
                    z10 = r5.A0g;
                    num = 0Rv.A00;
                    r3 = Fv3.A0b(r1);
                    if (!z7) {
                        1Rt r35 = 20Y.A0T(Fv6.A0O(r0, 2J6.A0H()), function1A02);
                        ArrayList arrayListA0z2 = 001.A0z();
                        r11 = Fv8.A0S(r0, 100);
                        if (!z) {
                            if (this.A0M) {
                            }
                        }
                        2JR r84 = 2JR.A03;
                        if (z18) {
                            PaintDrawable paintDrawable = new PaintDrawable();
                            paintDrawable.setShape(new OvalShape());
                            paintDrawable.setShaderFactory(new C1686LAc(0));
                            r11 = 20Y.A02(paintDrawable, r11);
                        }
                        ArrayList arrayListA0z3 = 001.A0z();
                        if (z) {
                            MigColorScheme migColorScheme = this.A02;
                            csz.A0q(migColorScheme, 1);
                            float fFzs = r3.Fzs(2J6.A08());
                            String strA0j = 0SF.A0j("https://scontent.xx.fbcdn.net/mci_ab/uap/asset_manager/?ab_b=e&ab_page=ras&ab_entry=AQAGMkNbuVOj&cfg=d$", "x", 18m.A00(r3.A00.A0B) > 2.0f ? 3 : 2);
                            int iFZ9 = migColorScheme.FZ9(1gz.A0I);
                            9A6 r6 = Fv3.A0Z();
                            r6.setShape(0);
                            r6.setCornerRadius(fFzs);
                            r6.setColor(iFZ9);
                            aNi = AbstractC5298Mls.A00(MVC.A00, 8f6.A00(fFzs), r3, r6, strA0j, "watch_party_nba_league_mark", 34.0f, 80.0f);
                        } else if (this.A0M) {
                            aNi = new ANi(L78.A00.A0Q(2J6.A0c(34.0f)).A0P(2J6.A0c(80.0f)), ANb.A00(0), ANe.A04, r3.Fzs(2J6.A08()));
                        } else {
                            aNi = 8hY.A0k(r3, "🏀", 2J6.A0b(48.0f));
                        }
                        arrayListA0z3.add(aNi);
                        arrayListA0z2.add(new 2JV(r11, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r83, r84, (5tT) null, (String) null, arrayListA0z3, false));
                        String strA0I = 2ZT.A0I(r3, i);
                        20V r63 = 20V.A07;
                        2QF r61 = 2QF.A0B;
                        MigColorScheme migColorScheme2 = this.A02;
                        2Qs r59 = 2Qs.A02;
                        1Rt r58 = 2H1.A0S(r0, Fv5.A0u());
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                        5dD r56 = 1VA.A03;
                        2QN r60 = 2QN.A04;
                        arrayListA0z2.add(new 2QO(alignment, truncateAt, r56, (5nA) null, r58, r59, r60, r61, (5Dq) null, r63, migColorScheme2, (4Yd) null, (4Yc) null, strA0I, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                        String strA0I2 = 2ZT.A0I(r3, i2);
                        20V r64 = 20V.A02;
                        2QF r62 = 2QF.A0D;
                        MigColorScheme migColorScheme3 = this.A02;
                        r2 = 2QH.A04;
                        1S9 r7 = 1S9.A07(r2);
                        1S9 r9 = 1S9.A07(r2);
                        if (z5) {
                            iA00 = 26;
                        } else {
                            iA00 = r2.A00();
                        }
                        arrayListA0z2.add(new 2QO(alignment, truncateAt, r56, (5nA) null, 2H1.A0s(r0, r7, r9, Fv7.A0x(iA00)), r59, r60, r62, (5Dq) null, r64, migColorScheme3, (4Yd) null, (4Yc) null, strA0I2, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                        8ek.A02(new 2IP(r35, (1S9) null, (1S9) null, (2JS) null, r83, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false), r3, "header");
                    }
                    if (z6) {
                        boolean z19 = z5;
                        8ek.A01(A03(r3, str, function1A03, function1A02, z19), r3, (9Ua) null, "controls", -1.0f, z19);
                    }
                    z11 = this.A0N;
                    if (z11) {
                        8ek.A02(new GWY(2H1.A0V(2QL.A01(r0), 1S9.A07(2QH.A06)), 2HT.A02, this.A02, 2JR.A03, (Float) null), r3, "loading");
                    }
                    if (z4) {
                        if (!z11) {
                            i3 = 0;
                            for (Object obj : listA14) {
                                i4 = i3 + 1;
                                if (i3 >= 0) {
                                    3Bc.A0L();
                                    throw 0S4.createAndThrow();
                                }
                                c2453LcK = (C2453LcK) obj;
                                String str5 = this.A05;
                                String str6 = c2453LcK.A03;
                                boolean zAreEqual = csz.areEqual(str5, str6);
                                String strA0b = 0SF.A0b("team_", str6);
                                Object[] objArr = {c2453LcK, Boolean.valueOf(zAreEqual), this.A02, this.A08, Boolean.valueOf(this.A0L), Boolean.valueOf(this.A0Q)};
                                L7L l7l = new L7L(5, this, c2453LcK, zAreEqual);
                                r8 = r3.A01;
                                8el.A04(r8, strA0b, new G08(l7l, r3, 6), objArr, -1.0f, false);
                                if (i3 < 18k.A0C(listA14)) {
                                    8el.A04(r8, 0SF.A0b("divider_team_", c2453LcK.A03), new G08(L8W.A03(this, 97), r3, 6), new Object[]{this.A02}, -1.0f, false);
                                }
                                i3 = i4;
                            }
                        }
                        arrayListA0z.add(new 8er((6C6) null, (6CF) null, (5yA) null, (9S6) null, (2Cj) null, r33, (2rI) null, (5pK) null, 9Pv.A0A(r1, xte, AbstractC1601L6u.A03(r1, 1, jA07), z9, z10), r3.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, true, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false));
                        if (this.A0R) {
                            arrayListA0z.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, 2H1.A0k(2QL.A01(r0), 1S9.A07(2QH.A06), Fv8.A0l()), 2Qs.A02, 2QN.A04, 2QF.A0D, (5Dq) null, 20V.A04, this.A02, (4Yd) null, (4Yc) null, 2ZT.A0I(r100, 2132040512), (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                        }
                        zA1W = 001.A1W(enumC4119MCo, enumC4119MCo2);
                        if (c2444LcB != null) {
                            u9p = c2444LcB.A01;
                        } else {
                            u9p = null;
                        }
                        if (this.A0K) {
                        }
                        str2 = this.A05;
                        if (str2 != null) {
                            it = list6.iterator();
                            do {
                                if (it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                            } while (!csz.areEqual(((C2453LcK) next).A03, str2));
                            c2453LcK2 = (C2453LcK) next;
                        } else {
                            c2453LcK2 = null;
                        }
                        z13 = this.A0K;
                        c5792Mvc = null;
                        if (!z13) {
                        }
                        if (!z13) {
                            if (c2453LcK2 != null) {
                            }
                        }
                        z16 = this.A0L;
                        if (z16) {
                            z17 = false;
                        } else {
                            z17 = false;
                        }
                        if (zA1W) {
                            if (!z13) {
                                i5 = 2132040526;
                            } else if (c2453LcK2 != null) {
                                i5 = 2132040543;
                                if (!c2453LcK2.A0A) {
                                    i5 = 2132040528;
                                }
                            } else {
                                i5 = 2132040528;
                            }
                        } else if (!z3) {
                            i5 = 2132040527;
                        } else if (!z13) {
                            i5 = 2132040526;
                        } else if (z12) {
                            i5 = 2132040542;
                        } else {
                            i5 = 2132040522;
                            if (u9p == U9P.A03) {
                                i5 = 2132040540;
                            }
                        }
                        String strA0I3 = 2ZT.A0I(r100, i5);
                        MigColorScheme migColorScheme4 = this.A02;
                        if (zA1W) {
                            if (z16) {
                                if (z14) {
                                    c5792Mvc = new C5792Mvc(this, 6);
                                } else if (z15) {
                                    c5792Mvc = new C5792Mvc(this, 7);
                                }
                            }
                        } else if (z12) {
                            c5792Mvc = new C5792Mvc(this, 5);
                        } else if (z16) {
                            c5792Mvc = new C5792Mvc(this, 4);
                        }
                        GYr gYr = new GYr(Fv6.A0e(2QL.A01(r0), Fv8.A0n(), Fv6.A05(2QH.A05)), 2QF.A0D, c5792Mvc, 8fq.A02, migColorScheme4, strA0I3, (CharSequence) null, (CharSequence) null, z17);
                        AjZ.A00(gYr, 0SF.A1V("live_updates_bottom_button:", z17));
                        arrayListA0z.add(gYr);
                        return new 2IP(r89, (1S9) null, (1S9) null, (2JS) null, r83, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    }
                    if (!z11) {
                        if (!list3.isEmpty()) {
                            A07(r3, 2ZT.A0I(r3, 2132040520), "live", function1A02);
                            i10 = 0;
                            for (Object obj2 : list3) {
                                i11 = i10 + 1;
                                if (i10 >= 0) {
                                    3Bc.A0L();
                                    throw 0S4.createAndThrow();
                                }
                                c2444LcB3 = (C2444LcB) obj2;
                                A06(r3, c2444LcB3);
                                if (i10 >= 18k.A0C(list3)) {
                                    A05(r3, c2444LcB3);
                                } else {
                                    A05(r3, c2444LcB3);
                                }
                                i10 = i11;
                            }
                        }
                        if (!list4.isEmpty()) {
                            i6 = 0;
                            for (Object obj3 : listA13) {
                                i7 = i6 + 1;
                                if (i6 >= 0) {
                                    02y r10 = (02y) obj3;
                                    String str7 = (String) r10.first;
                                    list = (List) r10.second;
                                    A07(r3, str7, String.valueOf(i6), function1A02);
                                    i8 = 0;
                                    for (Object obj4 : list) {
                                        i9 = i8 + 1;
                                        if (i8 >= 0) {
                                            c2444LcB2 = (C2444LcB) obj4;
                                            A06(r3, c2444LcB2);
                                            if (i8 >= 18k.A0C(list)) {
                                                A05(r3, c2444LcB2);
                                            } else {
                                                A05(r3, c2444LcB2);
                                            }
                                            i8 = i9;
                                        }
                                    }
                                    i6 = i7;
                                }
                                3Bc.A0L();
                                throw 0S4.createAndThrow();
                            }
                        }
                    }
                    arrayListA0z.add(new 8er((6C6) null, (6CF) null, (5yA) null, (9S6) null, (2Cj) null, r33, (2rI) null, (5pK) null, 9Pv.A0A(r1, xte, AbstractC1601L6u.A03(r1, 1, jA07), z9, z10), r3.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, true, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false));
                    if (this.A0R) {
                        arrayListA0z.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, 2H1.A0k(2QL.A01(r0), 1S9.A07(2QH.A06), Fv8.A0l()), 2Qs.A02, 2QN.A04, 2QF.A0D, (5Dq) null, 20V.A04, this.A02, (4Yd) null, (4Yc) null, 2ZT.A0I(r100, 2132040512), (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                    }
                    zA1W = 001.A1W(enumC4119MCo, enumC4119MCo2);
                    if (c2444LcB != null) {
                        u9p = c2444LcB.A01;
                    } else {
                        u9p = null;
                    }
                    if (this.A0K) {
                    }
                    str2 = this.A05;
                    if (str2 != null) {
                        it = list6.iterator();
                        do {
                            if (it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (!csz.areEqual(((C2453LcK) next).A03, str2));
                        c2453LcK2 = (C2453LcK) next;
                    } else {
                        c2453LcK2 = null;
                    }
                    z13 = this.A0K;
                    c5792Mvc = null;
                    if (!z13) {
                    }
                    if (!z13) {
                        if (c2453LcK2 != null) {
                        }
                    }
                    z16 = this.A0L;
                    if (z16) {
                        z17 = false;
                    } else {
                        z17 = false;
                    }
                    if (zA1W) {
                        if (!z13) {
                            i5 = 2132040526;
                        } else if (c2453LcK2 != null) {
                            i5 = 2132040543;
                            if (!c2453LcK2.A0A) {
                                i5 = 2132040528;
                            }
                        } else {
                            i5 = 2132040528;
                        }
                    } else if (!z3) {
                        i5 = 2132040527;
                    } else if (!z13) {
                        i5 = 2132040526;
                    } else if (z12) {
                        i5 = 2132040542;
                    } else {
                        i5 = 2132040522;
                        if (u9p == U9P.A03) {
                            i5 = 2132040540;
                        }
                    }
                    String strA0I4 = 2ZT.A0I(r100, i5);
                    MigColorScheme migColorScheme5 = this.A02;
                    if (zA1W) {
                        if (z12) {
                            c5792Mvc = new C5792Mvc(this, 5);
                        } else if (z16) {
                            c5792Mvc = new C5792Mvc(this, 4);
                        }
                    } else if (z16) {
                        if (z14) {
                            c5792Mvc = new C5792Mvc(this, 6);
                        } else if (z15) {
                            c5792Mvc = new C5792Mvc(this, 7);
                        }
                    }
                    GYr gYr2 = new GYr(Fv6.A0e(2QL.A01(r0), Fv8.A0n(), Fv6.A05(2QH.A05)), 2QF.A0D, c5792Mvc, 8fq.A02, migColorScheme5, strA0I4, (CharSequence) null, (CharSequence) null, z17);
                    AjZ.A00(gYr2, 0SF.A1V("live_updates_bottom_button:", z17));
                    arrayListA0z.add(gYr2);
                    return new 2IP(r89, (1S9) null, (1S9) null, (2JS) null, r83, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                }
                z4 = true;
                if (enumC4119MCo != null) {
                    z5 = true;
                    if (this.A00 == null) {
                        z5 = false;
                        z6 = false;
                        if (this.A0P) {
                        }
                    }
                } else {
                    z5 = false;
                    z6 = false;
                    if (this.A0P) {
                    }
                }
                r100.A09(760644278, 0);
                z7 = this.A0O;
                str = (String) C1617L7k.A01(r100, this, new Object[]{Boolean.valueOf(z7)}, 98);
                r100.A07();
                r83 = 2JS.A04;
                z8 = this.A0P;
                r0 = 1Rt.A02;
                if (z8) {
                    r0 = 2H1.A08(r0, 100.0f);
                }
                r89 = L8W.A00(2H1.A03(r0, 100.0f), this, 94);
                arrayListA0z = 001.A0z();
                if (z6 && z7) {
                    arrayListA0z.add(A03(r100, str, function1A03, function1A02, z5));
                }
                r33 = 2QL.A0Q(r0, (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null);
                jA07 = ANS.A07();
                r1 = r100.A0D;
                04s r12 = r1.A03.A01;
                xte = r12.A06;
                z9 = r12.A0O;
                z10 = r12.A0g;
                num = 0Rv.A00;
                r3 = Fv3.A0b(r1);
                if (!z7) {
                    1Rt r36 = 20Y.A0T(Fv6.A0O(r0, 2J6.A0H()), function1A02);
                    ArrayList arrayListA0z4 = 001.A0z();
                    r11 = Fv8.A0S(r0, 100);
                    if (!z) {
                        z18 = this.A0M ? false : true;
                    }
                    2JR r85 = 2JR.A03;
                    if (z18) {
                        PaintDrawable paintDrawable2 = new PaintDrawable();
                        paintDrawable2.setShape(new OvalShape());
                        paintDrawable2.setShaderFactory(new C1686LAc(0));
                        r11 = 20Y.A02(paintDrawable2, r11);
                    }
                    ArrayList arrayListA0z5 = 001.A0z();
                    if (z) {
                        MigColorScheme migColorScheme6 = this.A02;
                        csz.A0q(migColorScheme6, 1);
                        float fFzs2 = r3.Fzs(2J6.A08());
                        String strA0j2 = 0SF.A0j("https://scontent.xx.fbcdn.net/mci_ab/uap/asset_manager/?ab_b=e&ab_page=ras&ab_entry=AQAGMkNbuVOj&cfg=d$", "x", 18m.A00(r3.A00.A0B) > 2.0f ? 3 : 2);
                        int iFZ10 = migColorScheme6.FZ9(1gz.A0I);
                        9A6 r13 = Fv3.A0Z();
                        r13.setShape(0);
                        r13.setCornerRadius(fFzs2);
                        r13.setColor(iFZ10);
                        aNi = AbstractC5298Mls.A00(MVC.A00, 8f6.A00(fFzs2), r3, r13, strA0j2, "watch_party_nba_league_mark", 34.0f, 80.0f);
                    } else if (this.A0M) {
                        aNi = new ANi(L78.A00.A0Q(2J6.A0c(34.0f)).A0P(2J6.A0c(80.0f)), ANb.A00(0), ANe.A04, r3.Fzs(2J6.A08()));
                    } else {
                        aNi = 8hY.A0k(r3, "🏀", 2J6.A0b(48.0f));
                    }
                    arrayListA0z5.add(aNi);
                    arrayListA0z4.add(new 2JV(r11, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r83, r85, (5tT) null, (String) null, arrayListA0z5, false));
                    String strA0I5 = 2ZT.A0I(r3, i);
                    20V r65 = 20V.A07;
                    2QF r66 = 2QF.A0B;
                    MigColorScheme migColorScheme7 = this.A02;
                    2Qs r510 = 2Qs.A02;
                    1Rt r511 = 2H1.A0S(r0, Fv5.A0u());
                    TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                    5dD r57 = 1VA.A03;
                    2QN r67 = 2QN.A04;
                    arrayListA0z4.add(new 2QO(alignment2, truncateAt2, r57, (5nA) null, r511, r510, r67, r66, (5Dq) null, r65, migColorScheme7, (4Yd) null, (4Yc) null, strA0I5, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                    String strA0I6 = 2ZT.A0I(r3, i2);
                    20V r68 = 20V.A02;
                    2QF r69 = 2QF.A0D;
                    MigColorScheme migColorScheme8 = this.A02;
                    r2 = 2QH.A04;
                    1S9 r14 = 1S9.A07(r2);
                    1S9 r15 = 1S9.A07(r2);
                    if (z5) {
                        iA00 = 26;
                    } else {
                        iA00 = r2.A00();
                    }
                    arrayListA0z4.add(new 2QO(alignment2, truncateAt2, r57, (5nA) null, 2H1.A0s(r0, r14, r15, Fv7.A0x(iA00)), r510, r67, r69, (5Dq) null, r68, migColorScheme8, (4Yd) null, (4Yc) null, strA0I6, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                    8ek.A02(new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, r83, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false), r3, "header");
                }
                if (z6 && !z7) {
                    boolean z110 = z5;
                    8ek.A01(A03(r3, str, function1A03, function1A02, z110), r3, (9Ua) null, "controls", -1.0f, z110);
                }
                z11 = this.A0N;
                if (z11) {
                    8ek.A02(new GWY(2H1.A0V(2QL.A01(r0), 1S9.A07(2QH.A06)), 2HT.A02, this.A02, 2JR.A03, (Float) null), r3, "loading");
                }
                if (z4) {
                    if (!z11) {
                        i3 = 0;
                        while (r13.hasNext()) {
                            i4 = i3 + 1;
                            if (i3 >= 0) {
                                3Bc.A0L();
                                throw 0S4.createAndThrow();
                            }
                            c2453LcK = (C2453LcK) obj;
                            String str8 = this.A05;
                            String str9 = c2453LcK.A03;
                            boolean zAreEqual2 = csz.areEqual(str8, str9);
                            String strA0b2 = 0SF.A0b("team_", str9);
                            Object[] objArr2 = {c2453LcK, Boolean.valueOf(zAreEqual2), this.A02, this.A08, Boolean.valueOf(this.A0L), Boolean.valueOf(this.A0Q)};
                            L7L l7l2 = new L7L(5, this, c2453LcK, zAreEqual2);
                            r8 = r3.A01;
                            8el.A04(r8, strA0b2, new G08(l7l2, r3, 6), objArr2, -1.0f, false);
                            if (i3 < 18k.A0C(listA14)) {
                                8el.A04(r8, 0SF.A0b("divider_team_", c2453LcK.A03), new G08(L8W.A03(this, 97), r3, 6), new Object[]{this.A02}, -1.0f, false);
                            }
                            i3 = i4;
                        }
                    }
                    arrayListA0z.add(new 8er((6C6) null, (6CF) null, (5yA) null, (9S6) null, (2Cj) null, r33, (2rI) null, (5pK) null, 9Pv.A0A(r1, xte, AbstractC1601L6u.A03(r1, 1, jA07), z9, z10), r3.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, true, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false));
                    if (this.A0R) {
                        arrayListA0z.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, 2H1.A0k(2QL.A01(r0), 1S9.A07(2QH.A06), Fv8.A0l()), 2Qs.A02, 2QN.A04, 2QF.A0D, (5Dq) null, 20V.A04, this.A02, (4Yd) null, (4Yc) null, 2ZT.A0I(r100, 2132040512), (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                    }
                    zA1W = 001.A1W(enumC4119MCo, enumC4119MCo2);
                    if (c2444LcB != null) {
                        u9p = c2444LcB.A01;
                    } else {
                        u9p = null;
                    }
                    if (this.A0K) {
                    }
                    str2 = this.A05;
                    if (str2 != null) {
                        it = list6.iterator();
                        do {
                            if (it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (!csz.areEqual(((C2453LcK) next).A03, str2));
                        c2453LcK2 = (C2453LcK) next;
                    } else {
                        c2453LcK2 = null;
                    }
                    z13 = this.A0K;
                    c5792Mvc = null;
                    if (!z13) {
                    }
                    if (!z13) {
                        if (c2453LcK2 != null) {
                        }
                    }
                    z16 = this.A0L;
                    if (z16) {
                        z17 = false;
                    } else {
                        z17 = false;
                    }
                    if (zA1W) {
                        if (!z13) {
                            i5 = 2132040526;
                        } else if (c2453LcK2 != null) {
                            i5 = 2132040543;
                            if (!c2453LcK2.A0A) {
                                i5 = 2132040528;
                            }
                        } else {
                            i5 = 2132040528;
                        }
                    } else if (!z3) {
                        i5 = 2132040527;
                    } else if (!z13) {
                        i5 = 2132040526;
                    } else if (z12) {
                        i5 = 2132040542;
                    } else {
                        i5 = 2132040522;
                        if (u9p == U9P.A03) {
                            i5 = 2132040540;
                        }
                    }
                    String strA0I7 = 2ZT.A0I(r100, i5);
                    MigColorScheme migColorScheme9 = this.A02;
                    if (zA1W) {
                        if (z12) {
                            c5792Mvc = new C5792Mvc(this, 5);
                        } else if (z16) {
                            c5792Mvc = new C5792Mvc(this, 4);
                        }
                    } else if (z16) {
                        if (z14) {
                            c5792Mvc = new C5792Mvc(this, 6);
                        } else if (z15) {
                            c5792Mvc = new C5792Mvc(this, 7);
                        }
                    }
                    GYr gYr3 = new GYr(Fv6.A0e(2QL.A01(r0), Fv8.A0n(), Fv6.A05(2QH.A05)), 2QF.A0D, c5792Mvc, 8fq.A02, migColorScheme9, strA0I7, (CharSequence) null, (CharSequence) null, z17);
                    AjZ.A00(gYr3, 0SF.A1V("live_updates_bottom_button:", z17));
                    arrayListA0z.add(gYr3);
                    return new 2IP(r89, (1S9) null, (1S9) null, (2JS) null, r83, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                }
                if (!z11) {
                    if (!list3.isEmpty()) {
                        A07(r3, 2ZT.A0I(r3, 2132040520), "live", function1A02);
                        i10 = 0;
                        while (r7.hasNext()) {
                            i11 = i10 + 1;
                            if (i10 >= 0) {
                                3Bc.A0L();
                                throw 0S4.createAndThrow();
                            }
                            c2444LcB3 = (C2444LcB) obj2;
                            A06(r3, c2444LcB3);
                            if (i10 >= 18k.A0C(list3) || !list4.isEmpty()) {
                                A05(r3, c2444LcB3);
                            }
                            i10 = i11;
                        }
                    }
                    if (!list4.isEmpty()) {
                        i6 = 0;
                        while (r13.hasNext()) {
                            i7 = i6 + 1;
                            if (i6 >= 0) {
                                02y r16 = (02y) obj3;
                                String str10 = (String) r16.first;
                                list = (List) r16.second;
                                A07(r3, str10, String.valueOf(i6), function1A02);
                                i8 = 0;
                                while (r11.hasNext()) {
                                    i9 = i8 + 1;
                                    if (i8 >= 0) {
                                        c2444LcB2 = (C2444LcB) obj4;
                                        A06(r3, c2444LcB2);
                                        if (i8 >= 18k.A0C(list) || i6 < 18k.A0C(listA13)) {
                                            A05(r3, c2444LcB2);
                                        }
                                        i8 = i9;
                                    }
                                }
                                i6 = i7;
                            }
                            3Bc.A0L();
                            throw 0S4.createAndThrow();
                        }
                    }
                }
                arrayListA0z.add(new 8er((6C6) null, (6CF) null, (5yA) null, (9S6) null, (2Cj) null, r33, (2rI) null, (5pK) null, 9Pv.A0A(r1, xte, AbstractC1601L6u.A03(r1, 1, jA07), z9, z10), r3.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, true, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false));
                if (this.A0R) {
                    arrayListA0z.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, 2H1.A0k(2QL.A01(r0), 1S9.A07(2QH.A06), Fv8.A0l()), 2Qs.A02, 2QN.A04, 2QF.A0D, (5Dq) null, 20V.A04, this.A02, (4Yd) null, (4Yc) null, 2ZT.A0I(r100, 2132040512), (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                }
                zA1W = 001.A1W(enumC4119MCo, enumC4119MCo2);
                if (c2444LcB != null) {
                    u9p = c2444LcB.A01;
                } else {
                    u9p = null;
                }
                if (this.A0K && this.A0J && c2444LcB != null) {
                    z12 = c2444LcB.A0P;
                }
                str2 = this.A05;
                if (str2 != null) {
                    it = list6.iterator();
                    do {
                        if (it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!csz.areEqual(((C2453LcK) next).A03, str2));
                    c2453LcK2 = (C2453LcK) next;
                } else {
                    c2453LcK2 = null;
                }
                z13 = this.A0K;
                c5792Mvc = null;
                if (!z13 && c2453LcK2 != null) {
                    z14 = c2453LcK2.A08 != null;
                }
                if (!z13) {
                    z15 = c2453LcK2 != null;
                }
                z16 = this.A0L;
                if (z16 || (!zA1W ? !z3 : !(z14 || z15))) {
                    z17 = false;
                } else {
                    z17 = true;
                }
                if (zA1W) {
                    if (!z13) {
                        i5 = 2132040526;
                    } else if (c2453LcK2 != null) {
                        i5 = 2132040543;
                        if (!c2453LcK2.A0A) {
                            i5 = 2132040528;
                        }
                    } else {
                        i5 = 2132040528;
                    }
                } else if (!z3) {
                    i5 = 2132040527;
                } else if (!z13) {
                    i5 = 2132040526;
                } else if (z12) {
                    i5 = 2132040542;
                } else {
                    i5 = 2132040522;
                    if (u9p == U9P.A03) {
                        i5 = 2132040540;
                    }
                }
                String strA0I8 = 2ZT.A0I(r100, i5);
                MigColorScheme migColorScheme10 = this.A02;
                if (zA1W) {
                    if (z12) {
                        c5792Mvc = new C5792Mvc(this, 5);
                    } else if (z16) {
                        c5792Mvc = new C5792Mvc(this, 4);
                    }
                } else if (z16) {
                    if (z14) {
                        c5792Mvc = new C5792Mvc(this, 6);
                    } else if (z15) {
                        c5792Mvc = new C5792Mvc(this, 7);
                    }
                }
                GYr gYr4 = new GYr(Fv6.A0e(2QL.A01(r0), Fv8.A0n(), Fv6.A05(2QH.A05)), 2QF.A0D, c5792Mvc, 8fq.A02, migColorScheme10, strA0I8, (CharSequence) null, (CharSequence) null, z17);
                AjZ.A00(gYr4, 0SF.A1V("live_updates_bottom_button:", z17));
                arrayListA0z.add(gYr4);
                return new 2IP(r89, (1S9) null, (1S9) null, (2JS) null, r83, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                z6 = true;
                r100.A09(760644278, 0);
                z7 = this.A0O;
                str = (String) C1617L7k.A01(r100, this, new Object[]{Boolean.valueOf(z7)}, 98);
                r100.A07();
                r83 = 2JS.A04;
                z8 = this.A0P;
                r0 = 1Rt.A02;
                if (z8) {
                    r0 = 2H1.A08(r0, 100.0f);
                }
                r89 = L8W.A00(2H1.A03(r0, 100.0f), this, 94);
                arrayListA0z = 001.A0z();
                if (z6) {
                    arrayListA0z.add(A03(r100, str, function1A03, function1A02, z5));
                }
                r33 = 2QL.A0Q(r0, (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null);
                jA07 = ANS.A07();
                r1 = r100.A0D;
                04s r17 = r1.A03.A01;
                xte = r17.A06;
                z9 = r17.A0O;
                z10 = r17.A0g;
                num = 0Rv.A00;
                r3 = Fv3.A0b(r1);
                if (!z7) {
                    1Rt r37 = 20Y.A0T(Fv6.A0O(r0, 2J6.A0H()), function1A02);
                    ArrayList arrayListA0z6 = 001.A0z();
                    r11 = Fv8.A0S(r0, 100);
                    if (!z) {
                        if (this.A0M) {
                        }
                    }
                    2JR r86 = 2JR.A03;
                    if (z18) {
                        PaintDrawable paintDrawable3 = new PaintDrawable();
                        paintDrawable3.setShape(new OvalShape());
                        paintDrawable3.setShaderFactory(new C1686LAc(0));
                        r11 = 20Y.A02(paintDrawable3, r11);
                    }
                    ArrayList arrayListA0z7 = 001.A0z();
                    if (z) {
                        MigColorScheme migColorScheme11 = this.A02;
                        csz.A0q(migColorScheme11, 1);
                        float fFzs3 = r3.Fzs(2J6.A08());
                        String strA0j3 = 0SF.A0j("https://scontent.xx.fbcdn.net/mci_ab/uap/asset_manager/?ab_b=e&ab_page=ras&ab_entry=AQAGMkNbuVOj&cfg=d$", "x", 18m.A00(r3.A00.A0B) > 2.0f ? 3 : 2);
                        int iFZ11 = migColorScheme11.FZ9(1gz.A0I);
                        9A6 r18 = Fv3.A0Z();
                        r18.setShape(0);
                        r18.setCornerRadius(fFzs3);
                        r18.setColor(iFZ11);
                        aNi = AbstractC5298Mls.A00(MVC.A00, 8f6.A00(fFzs3), r3, r18, strA0j3, "watch_party_nba_league_mark", 34.0f, 80.0f);
                    } else if (this.A0M) {
                        aNi = new ANi(L78.A00.A0Q(2J6.A0c(34.0f)).A0P(2J6.A0c(80.0f)), ANb.A00(0), ANe.A04, r3.Fzs(2J6.A08()));
                    } else {
                        aNi = 8hY.A0k(r3, "🏀", 2J6.A0b(48.0f));
                    }
                    arrayListA0z7.add(aNi);
                    arrayListA0z6.add(new 2JV(r11, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r83, r86, (5tT) null, (String) null, arrayListA0z7, false));
                    String strA0I9 = 2ZT.A0I(r3, i);
                    20V r610 = 20V.A07;
                    2QF r611 = 2QF.A0B;
                    MigColorScheme migColorScheme12 = this.A02;
                    2Qs r512 = 2Qs.A02;
                    1Rt r513 = 2H1.A0S(r0, Fv5.A0u());
                    TextUtils.TruncateAt truncateAt3 = TextUtils.TruncateAt.END;
                    Layout.Alignment alignment3 = Layout.Alignment.ALIGN_NORMAL;
                    5dD r514 = 1VA.A03;
                    2QN r612 = 2QN.A04;
                    arrayListA0z6.add(new 2QO(alignment3, truncateAt3, r514, (5nA) null, r513, r512, r612, r611, (5Dq) null, r610, migColorScheme12, (4Yd) null, (4Yc) null, strA0I9, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                    String strA0I10 = 2ZT.A0I(r3, i2);
                    20V r613 = 20V.A02;
                    2QF r614 = 2QF.A0D;
                    MigColorScheme migColorScheme13 = this.A02;
                    r2 = 2QH.A04;
                    1S9 r19 = 1S9.A07(r2);
                    1S9 r110 = 1S9.A07(r2);
                    if (z5) {
                        iA00 = 26;
                    } else {
                        iA00 = r2.A00();
                    }
                    arrayListA0z6.add(new 2QO(alignment3, truncateAt3, r514, (5nA) null, 2H1.A0s(r0, r19, r110, Fv7.A0x(iA00)), r512, r612, r614, (5Dq) null, r613, migColorScheme13, (4Yd) null, (4Yc) null, strA0I10, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                    8ek.A02(new 2IP(r37, (1S9) null, (1S9) null, (2JS) null, r83, (2JR) null, (5tT) null, (String) null, arrayListA0z6, false), r3, "header");
                }
                if (z6) {
                    boolean z111 = z5;
                    8ek.A01(A03(r3, str, function1A03, function1A02, z111), r3, (9Ua) null, "controls", -1.0f, z111);
                }
                z11 = this.A0N;
                if (z11) {
                    8ek.A02(new GWY(2H1.A0V(2QL.A01(r0), 1S9.A07(2QH.A06)), 2HT.A02, this.A02, 2JR.A03, (Float) null), r3, "loading");
                }
                if (z4) {
                    if (!z11) {
                        i3 = 0;
                        while (r13.hasNext()) {
                            i4 = i3 + 1;
                            if (i3 >= 0) {
                                3Bc.A0L();
                                throw 0S4.createAndThrow();
                            }
                            c2453LcK = (C2453LcK) obj;
                            String str11 = this.A05;
                            String str12 = c2453LcK.A03;
                            boolean zAreEqual3 = csz.areEqual(str11, str12);
                            String strA0b3 = 0SF.A0b("team_", str12);
                            Object[] objArr3 = {c2453LcK, Boolean.valueOf(zAreEqual3), this.A02, this.A08, Boolean.valueOf(this.A0L), Boolean.valueOf(this.A0Q)};
                            L7L l7l3 = new L7L(5, this, c2453LcK, zAreEqual3);
                            r8 = r3.A01;
                            8el.A04(r8, strA0b3, new G08(l7l3, r3, 6), objArr3, -1.0f, false);
                            if (i3 < 18k.A0C(listA14)) {
                                8el.A04(r8, 0SF.A0b("divider_team_", c2453LcK.A03), new G08(L8W.A03(this, 97), r3, 6), new Object[]{this.A02}, -1.0f, false);
                            }
                            i3 = i4;
                        }
                    }
                    arrayListA0z.add(new 8er((6C6) null, (6CF) null, (5yA) null, (9S6) null, (2Cj) null, r33, (2rI) null, (5pK) null, 9Pv.A0A(r1, xte, AbstractC1601L6u.A03(r1, 1, jA07), z9, z10), r3.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, true, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false));
                    if (this.A0R) {
                        arrayListA0z.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, 2H1.A0k(2QL.A01(r0), 1S9.A07(2QH.A06), Fv8.A0l()), 2Qs.A02, 2QN.A04, 2QF.A0D, (5Dq) null, 20V.A04, this.A02, (4Yd) null, (4Yc) null, 2ZT.A0I(r100, 2132040512), (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                    }
                    zA1W = 001.A1W(enumC4119MCo, enumC4119MCo2);
                    if (c2444LcB != null) {
                        u9p = c2444LcB.A01;
                    } else {
                        u9p = null;
                    }
                    if (this.A0K) {
                    }
                    str2 = this.A05;
                    if (str2 != null) {
                        it = list6.iterator();
                        do {
                            if (it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (!csz.areEqual(((C2453LcK) next).A03, str2));
                        c2453LcK2 = (C2453LcK) next;
                    } else {
                        c2453LcK2 = null;
                    }
                    z13 = this.A0K;
                    c5792Mvc = null;
                    if (!z13) {
                    }
                    if (!z13) {
                        if (c2453LcK2 != null) {
                        }
                    }
                    z16 = this.A0L;
                    if (z16) {
                        z17 = false;
                    } else {
                        z17 = false;
                    }
                    if (zA1W) {
                        if (!z13) {
                            i5 = 2132040526;
                        } else if (c2453LcK2 != null) {
                            i5 = 2132040543;
                            if (!c2453LcK2.A0A) {
                                i5 = 2132040528;
                            }
                        } else {
                            i5 = 2132040528;
                        }
                    } else if (!z3) {
                        i5 = 2132040527;
                    } else if (!z13) {
                        i5 = 2132040526;
                    } else if (z12) {
                        i5 = 2132040542;
                    } else {
                        i5 = 2132040522;
                        if (u9p == U9P.A03) {
                            i5 = 2132040540;
                        }
                    }
                    String strA0I11 = 2ZT.A0I(r100, i5);
                    MigColorScheme migColorScheme14 = this.A02;
                    if (zA1W) {
                        if (z12) {
                            c5792Mvc = new C5792Mvc(this, 5);
                        } else if (z16) {
                            c5792Mvc = new C5792Mvc(this, 4);
                        }
                    } else if (z16) {
                        if (z14) {
                            c5792Mvc = new C5792Mvc(this, 6);
                        } else if (z15) {
                            c5792Mvc = new C5792Mvc(this, 7);
                        }
                    }
                    GYr gYr5 = new GYr(Fv6.A0e(2QL.A01(r0), Fv8.A0n(), Fv6.A05(2QH.A05)), 2QF.A0D, c5792Mvc, 8fq.A02, migColorScheme14, strA0I11, (CharSequence) null, (CharSequence) null, z17);
                    AjZ.A00(gYr5, 0SF.A1V("live_updates_bottom_button:", z17));
                    arrayListA0z.add(gYr5);
                    return new 2IP(r89, (1S9) null, (1S9) null, (2JS) null, r83, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                }
                if (!z11) {
                    if (!list3.isEmpty()) {
                        A07(r3, 2ZT.A0I(r3, 2132040520), "live", function1A02);
                        i10 = 0;
                        while (r7.hasNext()) {
                            i11 = i10 + 1;
                            if (i10 >= 0) {
                                3Bc.A0L();
                                throw 0S4.createAndThrow();
                            }
                            c2444LcB3 = (C2444LcB) obj2;
                            A06(r3, c2444LcB3);
                            if (i10 >= 18k.A0C(list3)) {
                                A05(r3, c2444LcB3);
                            } else {
                                A05(r3, c2444LcB3);
                            }
                            i10 = i11;
                        }
                    }
                    if (!list4.isEmpty()) {
                        i6 = 0;
                        while (r13.hasNext()) {
                            i7 = i6 + 1;
                            if (i6 >= 0) {
                                02y r111 = (02y) obj3;
                                String str13 = (String) r111.first;
                                list = (List) r111.second;
                                A07(r3, str13, String.valueOf(i6), function1A02);
                                i8 = 0;
                                while (r11.hasNext()) {
                                    i9 = i8 + 1;
                                    if (i8 >= 0) {
                                        c2444LcB2 = (C2444LcB) obj4;
                                        A06(r3, c2444LcB2);
                                        if (i8 >= 18k.A0C(list)) {
                                            A05(r3, c2444LcB2);
                                        } else {
                                            A05(r3, c2444LcB2);
                                        }
                                        i8 = i9;
                                    }
                                }
                                i6 = i7;
                            }
                            3Bc.A0L();
                            throw 0S4.createAndThrow();
                        }
                    }
                }
                arrayListA0z.add(new 8er((6C6) null, (6CF) null, (5yA) null, (9S6) null, (2Cj) null, r33, (2rI) null, (5pK) null, 9Pv.A0A(r1, xte, AbstractC1601L6u.A03(r1, 1, jA07), z9, z10), r3.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, true, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false));
                if (this.A0R) {
                    arrayListA0z.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, 2H1.A0k(2QL.A01(r0), 1S9.A07(2QH.A06), Fv8.A0l()), 2Qs.A02, 2QN.A04, 2QF.A0D, (5Dq) null, 20V.A04, this.A02, (4Yd) null, (4Yc) null, 2ZT.A0I(r100, 2132040512), (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                }
                zA1W = 001.A1W(enumC4119MCo, enumC4119MCo2);
                if (c2444LcB != null) {
                    u9p = c2444LcB.A01;
                } else {
                    u9p = null;
                }
                if (this.A0K) {
                }
                str2 = this.A05;
                if (str2 != null) {
                    it = list6.iterator();
                    do {
                        if (it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!csz.areEqual(((C2453LcK) next).A03, str2));
                    c2453LcK2 = (C2453LcK) next;
                } else {
                    c2453LcK2 = null;
                }
                z13 = this.A0K;
                c5792Mvc = null;
                if (!z13) {
                }
                if (!z13) {
                    if (c2453LcK2 != null) {
                    }
                }
                z16 = this.A0L;
                if (z16) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                if (zA1W) {
                    if (!z13) {
                        i5 = 2132040526;
                    } else if (c2453LcK2 != null) {
                        i5 = 2132040543;
                        if (!c2453LcK2.A0A) {
                            i5 = 2132040528;
                        }
                    } else {
                        i5 = 2132040528;
                    }
                } else if (!z3) {
                    i5 = 2132040527;
                } else if (!z13) {
                    i5 = 2132040526;
                } else if (z12) {
                    i5 = 2132040542;
                } else {
                    i5 = 2132040522;
                    if (u9p == U9P.A03) {
                        i5 = 2132040540;
                    }
                }
                String strA0I12 = 2ZT.A0I(r100, i5);
                MigColorScheme migColorScheme15 = this.A02;
                if (zA1W) {
                    if (z12) {
                        c5792Mvc = new C5792Mvc(this, 5);
                    } else if (z16) {
                        c5792Mvc = new C5792Mvc(this, 4);
                    }
                } else if (z16) {
                    if (z14) {
                        c5792Mvc = new C5792Mvc(this, 6);
                    } else if (z15) {
                        c5792Mvc = new C5792Mvc(this, 7);
                    }
                }
                GYr gYr6 = new GYr(Fv6.A0e(2QL.A01(r0), Fv8.A0n(), Fv6.A05(2QH.A05)), 2QF.A0D, c5792Mvc, 8fq.A02, migColorScheme15, strA0I12, (CharSequence) null, (CharSequence) null, z17);
                AjZ.A00(gYr6, 0SF.A1V("live_updates_bottom_button:", z17));
                arrayListA0z.add(gYr6);
                return new 2IP(r89, (1S9) null, (1S9) null, (2JS) null, r83, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            }
            c2444LcB = null;
            z3 = false;
            r100.A09(760644276, 0);
            function1A02 = L8W.A02(r100, this, 95);
            r100.A09(760644277, 0);
            function1A03 = L8W.A02(r100, this, 96);
            enumC4119MCo = this.A01;
            if (enumC4119MCo != null) {
                i = 2132040518;
                i2 = 2132040519;
            } else {
                i = c2449LcGA00.A00;
                i2 = c2449LcGA00.A01;
            }
            enumC4119MCo2 = EnumC4119MCo.TEAMS;
            z4 = false;
            if (enumC4119MCo != enumC4119MCo2) {
                z5 = true;
                if (this.A00 == null) {
                    z5 = false;
                    z6 = false;
                    if (this.A0P) {
                    }
                }
                r100.A09(760644278, 0);
                z7 = this.A0O;
                str = (String) C1617L7k.A01(r100, this, new Object[]{Boolean.valueOf(z7)}, 98);
                r100.A07();
                r83 = 2JS.A04;
                z8 = this.A0P;
                r0 = 1Rt.A02;
                if (z8) {
                    r0 = 2H1.A08(r0, 100.0f);
                }
                r89 = L8W.A00(2H1.A03(r0, 100.0f), this, 94);
                arrayListA0z = 001.A0z();
                if (z6) {
                    arrayListA0z.add(A03(r100, str, function1A03, function1A02, z5));
                }
                r33 = 2QL.A0Q(r0, (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null);
                jA07 = ANS.A07();
                r1 = r100.A0D;
                04s r112 = r1.A03.A01;
                xte = r112.A06;
                z9 = r112.A0O;
                z10 = r112.A0g;
                num = 0Rv.A00;
                r3 = Fv3.A0b(r1);
                if (!z7) {
                    1Rt r38 = 20Y.A0T(Fv6.A0O(r0, 2J6.A0H()), function1A02);
                    ArrayList arrayListA0z8 = 001.A0z();
                    r11 = Fv8.A0S(r0, 100);
                    if (!z) {
                        if (this.A0M) {
                        }
                    }
                    2JR r87 = 2JR.A03;
                    if (z18) {
                        PaintDrawable paintDrawable4 = new PaintDrawable();
                        paintDrawable4.setShape(new OvalShape());
                        paintDrawable4.setShaderFactory(new C1686LAc(0));
                        r11 = 20Y.A02(paintDrawable4, r11);
                    }
                    ArrayList arrayListA0z9 = 001.A0z();
                    if (z) {
                        MigColorScheme migColorScheme16 = this.A02;
                        csz.A0q(migColorScheme16, 1);
                        float fFzs4 = r3.Fzs(2J6.A08());
                        String strA0j4 = 0SF.A0j("https://scontent.xx.fbcdn.net/mci_ab/uap/asset_manager/?ab_b=e&ab_page=ras&ab_entry=AQAGMkNbuVOj&cfg=d$", "x", 18m.A00(r3.A00.A0B) > 2.0f ? 3 : 2);
                        int iFZ12 = migColorScheme16.FZ9(1gz.A0I);
                        9A6 r113 = Fv3.A0Z();
                        r113.setShape(0);
                        r113.setCornerRadius(fFzs4);
                        r113.setColor(iFZ12);
                        aNi = AbstractC5298Mls.A00(MVC.A00, 8f6.A00(fFzs4), r3, r113, strA0j4, "watch_party_nba_league_mark", 34.0f, 80.0f);
                    } else if (this.A0M) {
                        aNi = new ANi(L78.A00.A0Q(2J6.A0c(34.0f)).A0P(2J6.A0c(80.0f)), ANb.A00(0), ANe.A04, r3.Fzs(2J6.A08()));
                    } else {
                        aNi = 8hY.A0k(r3, "🏀", 2J6.A0b(48.0f));
                    }
                    arrayListA0z9.add(aNi);
                    arrayListA0z8.add(new 2JV(r11, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r83, r87, (5tT) null, (String) null, arrayListA0z9, false));
                    String strA0I13 = 2ZT.A0I(r3, i);
                    20V r615 = 20V.A07;
                    2QF r616 = 2QF.A0B;
                    MigColorScheme migColorScheme17 = this.A02;
                    2Qs r515 = 2Qs.A02;
                    1Rt r516 = 2H1.A0S(r0, Fv5.A0u());
                    TextUtils.TruncateAt truncateAt4 = TextUtils.TruncateAt.END;
                    Layout.Alignment alignment4 = Layout.Alignment.ALIGN_NORMAL;
                    5dD r517 = 1VA.A03;
                    2QN r617 = 2QN.A04;
                    arrayListA0z8.add(new 2QO(alignment4, truncateAt4, r517, (5nA) null, r516, r515, r617, r616, (5Dq) null, r615, migColorScheme17, (4Yd) null, (4Yc) null, strA0I13, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                    String strA0I14 = 2ZT.A0I(r3, i2);
                    20V r618 = 20V.A02;
                    2QF r619 = 2QF.A0D;
                    MigColorScheme migColorScheme18 = this.A02;
                    r2 = 2QH.A04;
                    1S9 r114 = 1S9.A07(r2);
                    1S9 r115 = 1S9.A07(r2);
                    if (z5) {
                        iA00 = 26;
                    } else {
                        iA00 = r2.A00();
                    }
                    arrayListA0z8.add(new 2QO(alignment4, truncateAt4, r517, (5nA) null, 2H1.A0s(r0, r114, r115, Fv7.A0x(iA00)), r515, r617, r619, (5Dq) null, r618, migColorScheme18, (4Yd) null, (4Yc) null, strA0I14, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                    8ek.A02(new 2IP(r38, (1S9) null, (1S9) null, (2JS) null, r83, (2JR) null, (5tT) null, (String) null, arrayListA0z8, false), r3, "header");
                }
                if (z6) {
                    boolean z112 = z5;
                    8ek.A01(A03(r3, str, function1A03, function1A02, z112), r3, (9Ua) null, "controls", -1.0f, z112);
                }
                z11 = this.A0N;
                if (z11) {
                    8ek.A02(new GWY(2H1.A0V(2QL.A01(r0), 1S9.A07(2QH.A06)), 2HT.A02, this.A02, 2JR.A03, (Float) null), r3, "loading");
                }
                if (z4) {
                    if (!z11) {
                        i3 = 0;
                        while (r13.hasNext()) {
                            i4 = i3 + 1;
                            if (i3 >= 0) {
                                3Bc.A0L();
                                throw 0S4.createAndThrow();
                            }
                            c2453LcK = (C2453LcK) obj;
                            String str14 = this.A05;
                            String str15 = c2453LcK.A03;
                            boolean zAreEqual4 = csz.areEqual(str14, str15);
                            String strA0b4 = 0SF.A0b("team_", str15);
                            Object[] objArr4 = {c2453LcK, Boolean.valueOf(zAreEqual4), this.A02, this.A08, Boolean.valueOf(this.A0L), Boolean.valueOf(this.A0Q)};
                            L7L l7l4 = new L7L(5, this, c2453LcK, zAreEqual4);
                            r8 = r3.A01;
                            8el.A04(r8, strA0b4, new G08(l7l4, r3, 6), objArr4, -1.0f, false);
                            if (i3 < 18k.A0C(listA14)) {
                                8el.A04(r8, 0SF.A0b("divider_team_", c2453LcK.A03), new G08(L8W.A03(this, 97), r3, 6), new Object[]{this.A02}, -1.0f, false);
                            }
                            i3 = i4;
                        }
                    }
                    arrayListA0z.add(new 8er((6C6) null, (6CF) null, (5yA) null, (9S6) null, (2Cj) null, r33, (2rI) null, (5pK) null, 9Pv.A0A(r1, xte, AbstractC1601L6u.A03(r1, 1, jA07), z9, z10), r3.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, true, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false));
                    if (this.A0R) {
                        arrayListA0z.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, 2H1.A0k(2QL.A01(r0), 1S9.A07(2QH.A06), Fv8.A0l()), 2Qs.A02, 2QN.A04, 2QF.A0D, (5Dq) null, 20V.A04, this.A02, (4Yd) null, (4Yc) null, 2ZT.A0I(r100, 2132040512), (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                    }
                    zA1W = 001.A1W(enumC4119MCo, enumC4119MCo2);
                    if (c2444LcB != null) {
                        u9p = c2444LcB.A01;
                    } else {
                        u9p = null;
                    }
                    if (this.A0K) {
                    }
                    str2 = this.A05;
                    if (str2 != null) {
                        it = list6.iterator();
                        do {
                            if (it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (!csz.areEqual(((C2453LcK) next).A03, str2));
                        c2453LcK2 = (C2453LcK) next;
                    } else {
                        c2453LcK2 = null;
                    }
                    z13 = this.A0K;
                    c5792Mvc = null;
                    if (!z13) {
                    }
                    if (!z13) {
                        if (c2453LcK2 != null) {
                        }
                    }
                    z16 = this.A0L;
                    if (z16) {
                        z17 = false;
                    } else {
                        z17 = false;
                    }
                    if (zA1W) {
                        if (!z13) {
                            i5 = 2132040526;
                        } else if (c2453LcK2 != null) {
                            i5 = 2132040543;
                            if (!c2453LcK2.A0A) {
                                i5 = 2132040528;
                            }
                        } else {
                            i5 = 2132040528;
                        }
                    } else if (!z3) {
                        i5 = 2132040527;
                    } else if (!z13) {
                        i5 = 2132040526;
                    } else if (z12) {
                        i5 = 2132040542;
                    } else {
                        i5 = 2132040522;
                        if (u9p == U9P.A03) {
                            i5 = 2132040540;
                        }
                    }
                    String strA0I15 = 2ZT.A0I(r100, i5);
                    MigColorScheme migColorScheme19 = this.A02;
                    if (zA1W) {
                        if (z12) {
                            c5792Mvc = new C5792Mvc(this, 5);
                        } else if (z16) {
                            c5792Mvc = new C5792Mvc(this, 4);
                        }
                    } else if (z16) {
                        if (z14) {
                            c5792Mvc = new C5792Mvc(this, 6);
                        } else if (z15) {
                            c5792Mvc = new C5792Mvc(this, 7);
                        }
                    }
                    GYr gYr7 = new GYr(Fv6.A0e(2QL.A01(r0), Fv8.A0n(), Fv6.A05(2QH.A05)), 2QF.A0D, c5792Mvc, 8fq.A02, migColorScheme19, strA0I15, (CharSequence) null, (CharSequence) null, z17);
                    AjZ.A00(gYr7, 0SF.A1V("live_updates_bottom_button:", z17));
                    arrayListA0z.add(gYr7);
                    return new 2IP(r89, (1S9) null, (1S9) null, (2JS) null, r83, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                }
                if (!z11) {
                    if (!list3.isEmpty()) {
                        A07(r3, 2ZT.A0I(r3, 2132040520), "live", function1A02);
                        i10 = 0;
                        while (r7.hasNext()) {
                            i11 = i10 + 1;
                            if (i10 >= 0) {
                                3Bc.A0L();
                                throw 0S4.createAndThrow();
                            }
                            c2444LcB3 = (C2444LcB) obj2;
                            A06(r3, c2444LcB3);
                            if (i10 >= 18k.A0C(list3)) {
                                A05(r3, c2444LcB3);
                            } else {
                                A05(r3, c2444LcB3);
                            }
                            i10 = i11;
                        }
                    }
                    if (!list4.isEmpty()) {
                        i6 = 0;
                        while (r13.hasNext()) {
                            i7 = i6 + 1;
                            if (i6 >= 0) {
                                02y r116 = (02y) obj3;
                                String str16 = (String) r116.first;
                                list = (List) r116.second;
                                A07(r3, str16, String.valueOf(i6), function1A02);
                                i8 = 0;
                                while (r11.hasNext()) {
                                    i9 = i8 + 1;
                                    if (i8 >= 0) {
                                        c2444LcB2 = (C2444LcB) obj4;
                                        A06(r3, c2444LcB2);
                                        if (i8 >= 18k.A0C(list)) {
                                            A05(r3, c2444LcB2);
                                        } else {
                                            A05(r3, c2444LcB2);
                                        }
                                        i8 = i9;
                                    }
                                }
                                i6 = i7;
                            }
                            3Bc.A0L();
                            throw 0S4.createAndThrow();
                        }
                    }
                }
                arrayListA0z.add(new 8er((6C6) null, (6CF) null, (5yA) null, (9S6) null, (2Cj) null, r33, (2rI) null, (5pK) null, 9Pv.A0A(r1, xte, AbstractC1601L6u.A03(r1, 1, jA07), z9, z10), r3.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, true, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false));
                if (this.A0R) {
                    arrayListA0z.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, 2H1.A0k(2QL.A01(r0), 1S9.A07(2QH.A06), Fv8.A0l()), 2Qs.A02, 2QN.A04, 2QF.A0D, (5Dq) null, 20V.A04, this.A02, (4Yd) null, (4Yc) null, 2ZT.A0I(r100, 2132040512), (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                }
                zA1W = 001.A1W(enumC4119MCo, enumC4119MCo2);
                if (c2444LcB != null) {
                    u9p = c2444LcB.A01;
                } else {
                    u9p = null;
                }
                if (this.A0K) {
                }
                str2 = this.A05;
                if (str2 != null) {
                    it = list6.iterator();
                    do {
                        if (it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!csz.areEqual(((C2453LcK) next).A03, str2));
                    c2453LcK2 = (C2453LcK) next;
                } else {
                    c2453LcK2 = null;
                }
                z13 = this.A0K;
                c5792Mvc = null;
                if (!z13) {
                }
                if (!z13) {
                    if (c2453LcK2 != null) {
                    }
                }
                z16 = this.A0L;
                if (z16) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                if (zA1W) {
                    if (!z13) {
                        i5 = 2132040526;
                    } else if (c2453LcK2 != null) {
                        i5 = 2132040543;
                        if (!c2453LcK2.A0A) {
                            i5 = 2132040528;
                        }
                    } else {
                        i5 = 2132040528;
                    }
                } else if (!z3) {
                    i5 = 2132040527;
                } else if (!z13) {
                    i5 = 2132040526;
                } else if (z12) {
                    i5 = 2132040542;
                } else {
                    i5 = 2132040522;
                    if (u9p == U9P.A03) {
                        i5 = 2132040540;
                    }
                }
                String strA0I16 = 2ZT.A0I(r100, i5);
                MigColorScheme migColorScheme110 = this.A02;
                if (zA1W) {
                    if (z12) {
                        c5792Mvc = new C5792Mvc(this, 5);
                    } else if (z16) {
                        c5792Mvc = new C5792Mvc(this, 4);
                    }
                } else if (z16) {
                    if (z14) {
                        c5792Mvc = new C5792Mvc(this, 6);
                    } else if (z15) {
                        c5792Mvc = new C5792Mvc(this, 7);
                    }
                }
                GYr gYr8 = new GYr(Fv6.A0e(2QL.A01(r0), Fv8.A0n(), Fv6.A05(2QH.A05)), 2QF.A0D, c5792Mvc, 8fq.A02, migColorScheme110, strA0I16, (CharSequence) null, (CharSequence) null, z17);
                AjZ.A00(gYr8, 0SF.A1V("live_updates_bottom_button:", z17));
                arrayListA0z.add(gYr8);
                return new 2IP(r89, (1S9) null, (1S9) null, (2JS) null, r83, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            }
            z4 = true;
            if (enumC4119MCo != null) {
                z5 = true;
                if (this.A00 == null) {
                    z5 = false;
                    z6 = false;
                    if (this.A0P) {
                    }
                }
            } else {
                z5 = false;
                z6 = false;
                if (this.A0P) {
                }
            }
            r100.A09(760644278, 0);
            z7 = this.A0O;
            str = (String) C1617L7k.A01(r100, this, new Object[]{Boolean.valueOf(z7)}, 98);
            r100.A07();
            r83 = 2JS.A04;
            z8 = this.A0P;
            r0 = 1Rt.A02;
            if (z8) {
                r0 = 2H1.A08(r0, 100.0f);
            }
            r89 = L8W.A00(2H1.A03(r0, 100.0f), this, 94);
            arrayListA0z = 001.A0z();
            if (z6) {
                arrayListA0z.add(A03(r100, str, function1A03, function1A02, z5));
            }
            r33 = 2QL.A0Q(r0, (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null);
            jA07 = ANS.A07();
            r1 = r100.A0D;
            04s r117 = r1.A03.A01;
            xte = r117.A06;
            z9 = r117.A0O;
            z10 = r117.A0g;
            num = 0Rv.A00;
            r3 = Fv3.A0b(r1);
            if (!z7) {
                1Rt r39 = 20Y.A0T(Fv6.A0O(r0, 2J6.A0H()), function1A02);
                ArrayList arrayListA0z10 = 001.A0z();
                r11 = Fv8.A0S(r0, 100);
                if (!z) {
                    if (this.A0M) {
                    }
                }
                2JR r88 = 2JR.A03;
                if (z18) {
                    PaintDrawable paintDrawable5 = new PaintDrawable();
                    paintDrawable5.setShape(new OvalShape());
                    paintDrawable5.setShaderFactory(new C1686LAc(0));
                    r11 = 20Y.A02(paintDrawable5, r11);
                }
                ArrayList arrayListA0z11 = 001.A0z();
                if (z) {
                    MigColorScheme migColorScheme111 = this.A02;
                    csz.A0q(migColorScheme111, 1);
                    float fFzs5 = r3.Fzs(2J6.A08());
                    String strA0j5 = 0SF.A0j("https://scontent.xx.fbcdn.net/mci_ab/uap/asset_manager/?ab_b=e&ab_page=ras&ab_entry=AQAGMkNbuVOj&cfg=d$", "x", 18m.A00(r3.A00.A0B) > 2.0f ? 3 : 2);
                    int iFZ13 = migColorScheme111.FZ9(1gz.A0I);
                    9A6 r118 = Fv3.A0Z();
                    r118.setShape(0);
                    r118.setCornerRadius(fFzs5);
                    r118.setColor(iFZ13);
                    aNi = AbstractC5298Mls.A00(MVC.A00, 8f6.A00(fFzs5), r3, r118, strA0j5, "watch_party_nba_league_mark", 34.0f, 80.0f);
                } else if (this.A0M) {
                    aNi = new ANi(L78.A00.A0Q(2J6.A0c(34.0f)).A0P(2J6.A0c(80.0f)), ANb.A00(0), ANe.A04, r3.Fzs(2J6.A08()));
                } else {
                    aNi = 8hY.A0k(r3, "🏀", 2J6.A0b(48.0f));
                }
                arrayListA0z11.add(aNi);
                arrayListA0z10.add(new 2JV(r11, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r83, r88, (5tT) null, (String) null, arrayListA0z11, false));
                String strA0I17 = 2ZT.A0I(r3, i);
                20V r6110 = 20V.A07;
                2QF r6111 = 2QF.A0B;
                MigColorScheme migColorScheme112 = this.A02;
                2Qs r518 = 2Qs.A02;
                1Rt r519 = 2H1.A0S(r0, Fv5.A0u());
                TextUtils.TruncateAt truncateAt5 = TextUtils.TruncateAt.END;
                Layout.Alignment alignment5 = Layout.Alignment.ALIGN_NORMAL;
                5dD r5110 = 1VA.A03;
                2QN r6112 = 2QN.A04;
                arrayListA0z10.add(new 2QO(alignment5, truncateAt5, r5110, (5nA) null, r519, r518, r6112, r6111, (5Dq) null, r6110, migColorScheme112, (4Yd) null, (4Yc) null, strA0I17, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                String strA0I18 = 2ZT.A0I(r3, i2);
                20V r6113 = 20V.A02;
                2QF r6114 = 2QF.A0D;
                MigColorScheme migColorScheme113 = this.A02;
                r2 = 2QH.A04;
                1S9 r119 = 1S9.A07(r2);
                1S9 r1110 = 1S9.A07(r2);
                if (z5) {
                    iA00 = 26;
                } else {
                    iA00 = r2.A00();
                }
                arrayListA0z10.add(new 2QO(alignment5, truncateAt5, r5110, (5nA) null, 2H1.A0s(r0, r119, r1110, Fv7.A0x(iA00)), r518, r6112, r6114, (5Dq) null, r6113, migColorScheme113, (4Yd) null, (4Yc) null, strA0I18, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                8ek.A02(new 2IP(r39, (1S9) null, (1S9) null, (2JS) null, r83, (2JR) null, (5tT) null, (String) null, arrayListA0z10, false), r3, "header");
            }
            if (z6) {
                boolean z113 = z5;
                8ek.A01(A03(r3, str, function1A03, function1A02, z113), r3, (9Ua) null, "controls", -1.0f, z113);
            }
            z11 = this.A0N;
            if (z11) {
                8ek.A02(new GWY(2H1.A0V(2QL.A01(r0), 1S9.A07(2QH.A06)), 2HT.A02, this.A02, 2JR.A03, (Float) null), r3, "loading");
            }
            if (z4) {
                if (!z11) {
                    i3 = 0;
                    while (r13.hasNext()) {
                        i4 = i3 + 1;
                        if (i3 >= 0) {
                            3Bc.A0L();
                            throw 0S4.createAndThrow();
                        }
                        c2453LcK = (C2453LcK) obj;
                        String str17 = this.A05;
                        String str18 = c2453LcK.A03;
                        boolean zAreEqual5 = csz.areEqual(str17, str18);
                        String strA0b5 = 0SF.A0b("team_", str18);
                        Object[] objArr5 = {c2453LcK, Boolean.valueOf(zAreEqual5), this.A02, this.A08, Boolean.valueOf(this.A0L), Boolean.valueOf(this.A0Q)};
                        L7L l7l5 = new L7L(5, this, c2453LcK, zAreEqual5);
                        r8 = r3.A01;
                        8el.A04(r8, strA0b5, new G08(l7l5, r3, 6), objArr5, -1.0f, false);
                        if (i3 < 18k.A0C(listA14)) {
                            8el.A04(r8, 0SF.A0b("divider_team_", c2453LcK.A03), new G08(L8W.A03(this, 97), r3, 6), new Object[]{this.A02}, -1.0f, false);
                        }
                        i3 = i4;
                    }
                }
                arrayListA0z.add(new 8er((6C6) null, (6CF) null, (5yA) null, (9S6) null, (2Cj) null, r33, (2rI) null, (5pK) null, 9Pv.A0A(r1, xte, AbstractC1601L6u.A03(r1, 1, jA07), z9, z10), r3.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, true, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false));
                if (this.A0R) {
                    arrayListA0z.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, 2H1.A0k(2QL.A01(r0), 1S9.A07(2QH.A06), Fv8.A0l()), 2Qs.A02, 2QN.A04, 2QF.A0D, (5Dq) null, 20V.A04, this.A02, (4Yd) null, (4Yc) null, 2ZT.A0I(r100, 2132040512), (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                }
                zA1W = 001.A1W(enumC4119MCo, enumC4119MCo2);
                if (c2444LcB != null) {
                    u9p = c2444LcB.A01;
                } else {
                    u9p = null;
                }
                if (this.A0K) {
                }
                str2 = this.A05;
                if (str2 != null) {
                    it = list6.iterator();
                    do {
                        if (it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!csz.areEqual(((C2453LcK) next).A03, str2));
                    c2453LcK2 = (C2453LcK) next;
                } else {
                    c2453LcK2 = null;
                }
                z13 = this.A0K;
                c5792Mvc = null;
                if (!z13) {
                }
                if (!z13) {
                    if (c2453LcK2 != null) {
                    }
                }
                z16 = this.A0L;
                if (z16) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                if (zA1W) {
                    if (!z13) {
                        i5 = 2132040526;
                    } else if (c2453LcK2 != null) {
                        i5 = 2132040543;
                        if (!c2453LcK2.A0A) {
                            i5 = 2132040528;
                        }
                    } else {
                        i5 = 2132040528;
                    }
                } else if (!z3) {
                    i5 = 2132040527;
                } else if (!z13) {
                    i5 = 2132040526;
                } else if (z12) {
                    i5 = 2132040542;
                } else {
                    i5 = 2132040522;
                    if (u9p == U9P.A03) {
                        i5 = 2132040540;
                    }
                }
                String strA0I19 = 2ZT.A0I(r100, i5);
                MigColorScheme migColorScheme114 = this.A02;
                if (zA1W) {
                    if (z12) {
                        c5792Mvc = new C5792Mvc(this, 5);
                    } else if (z16) {
                        c5792Mvc = new C5792Mvc(this, 4);
                    }
                } else if (z16) {
                    if (z14) {
                        c5792Mvc = new C5792Mvc(this, 6);
                    } else if (z15) {
                        c5792Mvc = new C5792Mvc(this, 7);
                    }
                }
                GYr gYr9 = new GYr(Fv6.A0e(2QL.A01(r0), Fv8.A0n(), Fv6.A05(2QH.A05)), 2QF.A0D, c5792Mvc, 8fq.A02, migColorScheme114, strA0I19, (CharSequence) null, (CharSequence) null, z17);
                AjZ.A00(gYr9, 0SF.A1V("live_updates_bottom_button:", z17));
                arrayListA0z.add(gYr9);
                return new 2IP(r89, (1S9) null, (1S9) null, (2JS) null, r83, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            }
            if (!z11) {
                if (!list3.isEmpty()) {
                    A07(r3, 2ZT.A0I(r3, 2132040520), "live", function1A02);
                    i10 = 0;
                    while (r7.hasNext()) {
                        i11 = i10 + 1;
                        if (i10 >= 0) {
                            3Bc.A0L();
                            throw 0S4.createAndThrow();
                        }
                        c2444LcB3 = (C2444LcB) obj2;
                        A06(r3, c2444LcB3);
                        if (i10 >= 18k.A0C(list3)) {
                            A05(r3, c2444LcB3);
                        } else {
                            A05(r3, c2444LcB3);
                        }
                        i10 = i11;
                    }
                }
                if (!list4.isEmpty()) {
                    i6 = 0;
                    while (r13.hasNext()) {
                        i7 = i6 + 1;
                        if (i6 >= 0) {
                            02y r1111 = (02y) obj3;
                            String str19 = (String) r1111.first;
                            list = (List) r1111.second;
                            A07(r3, str19, String.valueOf(i6), function1A02);
                            i8 = 0;
                            while (r11.hasNext()) {
                                i9 = i8 + 1;
                                if (i8 >= 0) {
                                    c2444LcB2 = (C2444LcB) obj4;
                                    A06(r3, c2444LcB2);
                                    if (i8 >= 18k.A0C(list)) {
                                        A05(r3, c2444LcB2);
                                    } else {
                                        A05(r3, c2444LcB2);
                                    }
                                    i8 = i9;
                                }
                            }
                            i6 = i7;
                        }
                        3Bc.A0L();
                        throw 0S4.createAndThrow();
                    }
                }
            }
            arrayListA0z.add(new 8er((6C6) null, (6CF) null, (5yA) null, (9S6) null, (2Cj) null, r33, (2rI) null, (5pK) null, 9Pv.A0A(r1, xte, AbstractC1601L6u.A03(r1, 1, jA07), z9, z10), r3.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, true, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false));
            if (this.A0R) {
                arrayListA0z.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, 2H1.A0k(2QL.A01(r0), 1S9.A07(2QH.A06), Fv8.A0l()), 2Qs.A02, 2QN.A04, 2QF.A0D, (5Dq) null, 20V.A04, this.A02, (4Yd) null, (4Yc) null, 2ZT.A0I(r100, 2132040512), (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
            }
            zA1W = 001.A1W(enumC4119MCo, enumC4119MCo2);
            if (c2444LcB != null) {
                u9p = c2444LcB.A01;
            } else {
                u9p = null;
            }
            if (this.A0K) {
            }
            str2 = this.A05;
            if (str2 != null) {
                it = list6.iterator();
                do {
                    if (it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!csz.areEqual(((C2453LcK) next).A03, str2));
                c2453LcK2 = (C2453LcK) next;
            } else {
                c2453LcK2 = null;
            }
            z13 = this.A0K;
            c5792Mvc = null;
            if (!z13) {
            }
            if (!z13) {
                if (c2453LcK2 != null) {
                }
            }
            z16 = this.A0L;
            if (z16) {
                z17 = false;
            } else {
                z17 = false;
            }
            if (zA1W) {
                if (!z13) {
                    i5 = 2132040526;
                } else if (c2453LcK2 != null) {
                    i5 = 2132040543;
                    if (!c2453LcK2.A0A) {
                        i5 = 2132040528;
                    }
                } else {
                    i5 = 2132040528;
                }
            } else if (!z3) {
                i5 = 2132040527;
            } else if (!z13) {
                i5 = 2132040526;
            } else if (z12) {
                i5 = 2132040542;
            } else {
                i5 = 2132040522;
                if (u9p == U9P.A03) {
                    i5 = 2132040540;
                }
            }
            String strA0I110 = 2ZT.A0I(r100, i5);
            MigColorScheme migColorScheme115 = this.A02;
            if (zA1W) {
                if (z12) {
                    c5792Mvc = new C5792Mvc(this, 5);
                } else if (z16) {
                    c5792Mvc = new C5792Mvc(this, 4);
                }
            } else if (z16) {
                if (z14) {
                    c5792Mvc = new C5792Mvc(this, 6);
                } else if (z15) {
                    c5792Mvc = new C5792Mvc(this, 7);
                }
            }
            GYr gYr10 = new GYr(Fv6.A0e(2QL.A01(r0), Fv8.A0n(), Fv6.A05(2QH.A05)), 2QF.A0D, c5792Mvc, 8fq.A02, migColorScheme115, strA0I110, (CharSequence) null, (CharSequence) null, z17);
            AjZ.A00(gYr10, 0SF.A1V("live_updates_bottom_button:", z17));
            arrayListA0z.add(gYr10);
            return new 2IP(r89, (1S9) null, (1S9) null, (2JS) null, r83, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            z6 = true;
            r100.A09(760644278, 0);
            z7 = this.A0O;
            str = (String) C1617L7k.A01(r100, this, new Object[]{Boolean.valueOf(z7)}, 98);
            r100.A07();
            r83 = 2JS.A04;
            z8 = this.A0P;
            r0 = 1Rt.A02;
            if (z8) {
                r0 = 2H1.A08(r0, 100.0f);
            }
            r89 = L8W.A00(2H1.A03(r0, 100.0f), this, 94);
            arrayListA0z = 001.A0z();
            if (z6) {
                arrayListA0z.add(A03(r100, str, function1A03, function1A02, z5));
            }
            r33 = 2QL.A0Q(r0, (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null);
            jA07 = ANS.A07();
            r1 = r100.A0D;
            04s r1112 = r1.A03.A01;
            xte = r1112.A06;
            z9 = r1112.A0O;
            z10 = r1112.A0g;
            num = 0Rv.A00;
            r3 = Fv3.A0b(r1);
            if (!z7) {
                1Rt r310 = 20Y.A0T(Fv6.A0O(r0, 2J6.A0H()), function1A02);
                ArrayList arrayListA0z12 = 001.A0z();
                r11 = Fv8.A0S(r0, 100);
                if (!z) {
                    if (this.A0M) {
                    }
                }
                2JR r810 = 2JR.A03;
                if (z18) {
                    PaintDrawable paintDrawable6 = new PaintDrawable();
                    paintDrawable6.setShape(new OvalShape());
                    paintDrawable6.setShaderFactory(new C1686LAc(0));
                    r11 = 20Y.A02(paintDrawable6, r11);
                }
                ArrayList arrayListA0z13 = 001.A0z();
                if (z) {
                    MigColorScheme migColorScheme116 = this.A02;
                    csz.A0q(migColorScheme116, 1);
                    float fFzs6 = r3.Fzs(2J6.A08());
                    String strA0j6 = 0SF.A0j("https://scontent.xx.fbcdn.net/mci_ab/uap/asset_manager/?ab_b=e&ab_page=ras&ab_entry=AQAGMkNbuVOj&cfg=d$", "x", 18m.A00(r3.A00.A0B) > 2.0f ? 3 : 2);
                    int iFZ14 = migColorScheme116.FZ9(1gz.A0I);
                    9A6 r1113 = Fv3.A0Z();
                    r1113.setShape(0);
                    r1113.setCornerRadius(fFzs6);
                    r1113.setColor(iFZ14);
                    aNi = AbstractC5298Mls.A00(MVC.A00, 8f6.A00(fFzs6), r3, r1113, strA0j6, "watch_party_nba_league_mark", 34.0f, 80.0f);
                } else if (this.A0M) {
                    aNi = new ANi(L78.A00.A0Q(2J6.A0c(34.0f)).A0P(2J6.A0c(80.0f)), ANb.A00(0), ANe.A04, r3.Fzs(2J6.A08()));
                } else {
                    aNi = 8hY.A0k(r3, "🏀", 2J6.A0b(48.0f));
                }
                arrayListA0z13.add(aNi);
                arrayListA0z12.add(new 2JV(r11, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r83, r810, (5tT) null, (String) null, arrayListA0z13, false));
                String strA0I111 = 2ZT.A0I(r3, i);
                20V r6115 = 20V.A07;
                2QF r6116 = 2QF.A0B;
                MigColorScheme migColorScheme117 = this.A02;
                2Qs r5111 = 2Qs.A02;
                1Rt r5112 = 2H1.A0S(r0, Fv5.A0u());
                TextUtils.TruncateAt truncateAt6 = TextUtils.TruncateAt.END;
                Layout.Alignment alignment6 = Layout.Alignment.ALIGN_NORMAL;
                5dD r5113 = 1VA.A03;
                2QN r6117 = 2QN.A04;
                arrayListA0z12.add(new 2QO(alignment6, truncateAt6, r5113, (5nA) null, r5112, r5111, r6117, r6116, (5Dq) null, r6115, migColorScheme117, (4Yd) null, (4Yc) null, strA0I111, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                String strA0I112 = 2ZT.A0I(r3, i2);
                20V r6118 = 20V.A02;
                2QF r6119 = 2QF.A0D;
                MigColorScheme migColorScheme118 = this.A02;
                r2 = 2QH.A04;
                1S9 r1114 = 1S9.A07(r2);
                1S9 r1115 = 1S9.A07(r2);
                if (z5) {
                    iA00 = 26;
                } else {
                    iA00 = r2.A00();
                }
                arrayListA0z12.add(new 2QO(alignment6, truncateAt6, r5113, (5nA) null, 2H1.A0s(r0, r1114, r1115, Fv7.A0x(iA00)), r5111, r6117, r6119, (5Dq) null, r6118, migColorScheme118, (4Yd) null, (4Yc) null, strA0I112, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                8ek.A02(new 2IP(r310, (1S9) null, (1S9) null, (2JS) null, r83, (2JR) null, (5tT) null, (String) null, arrayListA0z12, false), r3, "header");
            }
            if (z6) {
                boolean z114 = z5;
                8ek.A01(A03(r3, str, function1A03, function1A02, z114), r3, (9Ua) null, "controls", -1.0f, z114);
            }
            z11 = this.A0N;
            if (z11) {
                8ek.A02(new GWY(2H1.A0V(2QL.A01(r0), 1S9.A07(2QH.A06)), 2HT.A02, this.A02, 2JR.A03, (Float) null), r3, "loading");
            }
            if (z4) {
                if (!z11) {
                    i3 = 0;
                    while (r13.hasNext()) {
                        i4 = i3 + 1;
                        if (i3 >= 0) {
                            3Bc.A0L();
                            throw 0S4.createAndThrow();
                        }
                        c2453LcK = (C2453LcK) obj;
                        String str110 = this.A05;
                        String str111 = c2453LcK.A03;
                        boolean zAreEqual6 = csz.areEqual(str110, str111);
                        String strA0b6 = 0SF.A0b("team_", str111);
                        Object[] objArr6 = {c2453LcK, Boolean.valueOf(zAreEqual6), this.A02, this.A08, Boolean.valueOf(this.A0L), Boolean.valueOf(this.A0Q)};
                        L7L l7l6 = new L7L(5, this, c2453LcK, zAreEqual6);
                        r8 = r3.A01;
                        8el.A04(r8, strA0b6, new G08(l7l6, r3, 6), objArr6, -1.0f, false);
                        if (i3 < 18k.A0C(listA14)) {
                            8el.A04(r8, 0SF.A0b("divider_team_", c2453LcK.A03), new G08(L8W.A03(this, 97), r3, 6), new Object[]{this.A02}, -1.0f, false);
                        }
                        i3 = i4;
                    }
                }
                arrayListA0z.add(new 8er((6C6) null, (6CF) null, (5yA) null, (9S6) null, (2Cj) null, r33, (2rI) null, (5pK) null, 9Pv.A0A(r1, xte, AbstractC1601L6u.A03(r1, 1, jA07), z9, z10), r3.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, true, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false));
                if (this.A0R) {
                    arrayListA0z.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, 2H1.A0k(2QL.A01(r0), 1S9.A07(2QH.A06), Fv8.A0l()), 2Qs.A02, 2QN.A04, 2QF.A0D, (5Dq) null, 20V.A04, this.A02, (4Yd) null, (4Yc) null, 2ZT.A0I(r100, 2132040512), (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                }
                zA1W = 001.A1W(enumC4119MCo, enumC4119MCo2);
                if (c2444LcB != null) {
                    u9p = c2444LcB.A01;
                } else {
                    u9p = null;
                }
                if (this.A0K) {
                }
                str2 = this.A05;
                if (str2 != null) {
                    it = list6.iterator();
                    do {
                        if (it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!csz.areEqual(((C2453LcK) next).A03, str2));
                    c2453LcK2 = (C2453LcK) next;
                } else {
                    c2453LcK2 = null;
                }
                z13 = this.A0K;
                c5792Mvc = null;
                if (!z13) {
                }
                if (!z13) {
                    if (c2453LcK2 != null) {
                    }
                }
                z16 = this.A0L;
                if (z16) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                if (zA1W) {
                    if (!z13) {
                        i5 = 2132040526;
                    } else if (c2453LcK2 != null) {
                        i5 = 2132040543;
                        if (!c2453LcK2.A0A) {
                            i5 = 2132040528;
                        }
                    } else {
                        i5 = 2132040528;
                    }
                } else if (!z3) {
                    i5 = 2132040527;
                } else if (!z13) {
                    i5 = 2132040526;
                } else if (z12) {
                    i5 = 2132040542;
                } else {
                    i5 = 2132040522;
                    if (u9p == U9P.A03) {
                        i5 = 2132040540;
                    }
                }
                String strA0I113 = 2ZT.A0I(r100, i5);
                MigColorScheme migColorScheme119 = this.A02;
                if (zA1W) {
                    if (z12) {
                        c5792Mvc = new C5792Mvc(this, 5);
                    } else if (z16) {
                        c5792Mvc = new C5792Mvc(this, 4);
                    }
                } else if (z16) {
                    if (z14) {
                        c5792Mvc = new C5792Mvc(this, 6);
                    } else if (z15) {
                        c5792Mvc = new C5792Mvc(this, 7);
                    }
                }
                GYr gYr11 = new GYr(Fv6.A0e(2QL.A01(r0), Fv8.A0n(), Fv6.A05(2QH.A05)), 2QF.A0D, c5792Mvc, 8fq.A02, migColorScheme119, strA0I113, (CharSequence) null, (CharSequence) null, z17);
                AjZ.A00(gYr11, 0SF.A1V("live_updates_bottom_button:", z17));
                arrayListA0z.add(gYr11);
                return new 2IP(r89, (1S9) null, (1S9) null, (2JS) null, r83, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            }
            if (!z11) {
                if (!list3.isEmpty()) {
                    A07(r3, 2ZT.A0I(r3, 2132040520), "live", function1A02);
                    i10 = 0;
                    while (r7.hasNext()) {
                        i11 = i10 + 1;
                        if (i10 >= 0) {
                            3Bc.A0L();
                            throw 0S4.createAndThrow();
                        }
                        c2444LcB3 = (C2444LcB) obj2;
                        A06(r3, c2444LcB3);
                        if (i10 >= 18k.A0C(list3)) {
                            A05(r3, c2444LcB3);
                        } else {
                            A05(r3, c2444LcB3);
                        }
                        i10 = i11;
                    }
                }
                if (!list4.isEmpty()) {
                    i6 = 0;
                    while (r13.hasNext()) {
                        i7 = i6 + 1;
                        if (i6 >= 0) {
                            02y r1116 = (02y) obj3;
                            String str112 = (String) r1116.first;
                            list = (List) r1116.second;
                            A07(r3, str112, String.valueOf(i6), function1A02);
                            i8 = 0;
                            while (r11.hasNext()) {
                                i9 = i8 + 1;
                                if (i8 >= 0) {
                                    c2444LcB2 = (C2444LcB) obj4;
                                    A06(r3, c2444LcB2);
                                    if (i8 >= 18k.A0C(list)) {
                                        A05(r3, c2444LcB2);
                                    } else {
                                        A05(r3, c2444LcB2);
                                    }
                                    i8 = i9;
                                }
                            }
                            i6 = i7;
                        }
                        3Bc.A0L();
                        throw 0S4.createAndThrow();
                    }
                }
            }
            arrayListA0z.add(new 8er((6C6) null, (6CF) null, (5yA) null, (9S6) null, (2Cj) null, r33, (2rI) null, (5pK) null, 9Pv.A0A(r1, xte, AbstractC1601L6u.A03(r1, 1, jA07), z9, z10), r3.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, true, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false));
            if (this.A0R) {
                arrayListA0z.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, 2H1.A0k(2QL.A01(r0), 1S9.A07(2QH.A06), Fv8.A0l()), 2Qs.A02, 2QN.A04, 2QF.A0D, (5Dq) null, 20V.A04, this.A02, (4Yd) null, (4Yc) null, 2ZT.A0I(r100, 2132040512), (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
            }
            zA1W = 001.A1W(enumC4119MCo, enumC4119MCo2);
            if (c2444LcB != null) {
                u9p = c2444LcB.A01;
            } else {
                u9p = null;
            }
            if (this.A0K) {
            }
            str2 = this.A05;
            if (str2 != null) {
                it = list6.iterator();
                do {
                    if (it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!csz.areEqual(((C2453LcK) next).A03, str2));
                c2453LcK2 = (C2453LcK) next;
            } else {
                c2453LcK2 = null;
            }
            z13 = this.A0K;
            c5792Mvc = null;
            if (!z13) {
            }
            if (!z13) {
                if (c2453LcK2 != null) {
                }
            }
            z16 = this.A0L;
            if (z16) {
                z17 = false;
            } else {
                z17 = false;
            }
            if (zA1W) {
                if (!z13) {
                    i5 = 2132040526;
                } else if (c2453LcK2 != null) {
                    i5 = 2132040543;
                    if (!c2453LcK2.A0A) {
                        i5 = 2132040528;
                    }
                } else {
                    i5 = 2132040528;
                }
            } else if (!z3) {
                i5 = 2132040527;
            } else if (!z13) {
                i5 = 2132040526;
            } else if (z12) {
                i5 = 2132040542;
            } else {
                i5 = 2132040522;
                if (u9p == U9P.A03) {
                    i5 = 2132040540;
                }
            }
            String strA0I114 = 2ZT.A0I(r100, i5);
            MigColorScheme migColorScheme1110 = this.A02;
            if (zA1W) {
                if (z12) {
                    c5792Mvc = new C5792Mvc(this, 5);
                } else if (z16) {
                    c5792Mvc = new C5792Mvc(this, 4);
                }
            } else if (z16) {
                if (z14) {
                    c5792Mvc = new C5792Mvc(this, 6);
                } else if (z15) {
                    c5792Mvc = new C5792Mvc(this, 7);
                }
            }
            GYr gYr12 = new GYr(Fv6.A0e(2QL.A01(r0), Fv8.A0n(), Fv6.A05(2QH.A05)), 2QF.A0D, c5792Mvc, 8fq.A02, migColorScheme1110, strA0I114, (CharSequence) null, (CharSequence) null, z17);
            AjZ.A00(gYr12, 0SF.A1V("live_updates_bottom_button:", z17));
            arrayListA0z.add(gYr12);
            return new 2IP(r89, (1S9) null, (1S9) null, (2JS) null, r83, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r100.A07();
            throw th;
        }
    }
}
