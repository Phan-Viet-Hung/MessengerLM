package X;

import android.net.Uri;
import android.text.BidiFormatter;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lor, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3177Lor extends 1NX {
    public MigColorScheme A00;
    public String A01;
    public String A02;
    public String A03;
    public List A04;
    public Function0 A05;
    public Function0 A06;
    public Function1 A07;
    public Function1 A08;
    public fum A09;
    public fum A0A;
    public fum A0B;
    public fum A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;

    /* JADX WARN: Code duplicated, block: B:32:0x027a  */
    public 1Jx render(2Gk r109) {
        8f0 r0;
        2IP r1;
        String str;
        ArrayList arrayList;
        Uri uriA07;
        csz.A0q(r109, 0);
        r109.A09(-1322050645, 0);
        try {
            62i r25 = (62i) L75.A01(r109, 70).getValue();
            List<C2489Lcx> list = this.A04;
            C2489Lcx c2489Lcx = (C2489Lcx) QJb.A0y(list);
            String str2 = null;
            if (c2489Lcx != null && c2489Lcx.A0E) {
                str2 = c2489Lcx.A06;
            }
            r109.A09(-1322050644, 0);
            2np r11 = L75.A00(r109, 71);
            r109.A09(-1322050643, 0);
            String str3 = this.A03;
            C6569NMr.A04(r109, r25, this, new Object[]{str3}, 138);
            20X r5 = Fv3.A0R(r109);
            1Rt r2 = Fv5.A0Q(r5, 100.0f);
            MigColorScheme migColorScheme = this.A00;
            1Rt r98 = Fv5.A0X(r2, migColorScheme);
            ArrayList arrayListA0z = 001.A0z();
            2JS r86 = 2JS.A04;
            1S9 r3 = Fv5.A0m();
            long jA0E = 2J6.A0E();
            1Rt r81 = 2H1.A0m(r5, r3, 1S9.A06(jA0E));
            ArrayList arrayListA0z2 = 001.A0z();
            String str4 = this.A01;
            if (str4 == null || (uriA07 = 09E.A07(str4)) == null) {
                2JR r33 = 2JR.A03;
                1Rt r4 = Fv4.A0S(r5, 2J6.A0A());
                MigColorScheme migColorScheme2 = this.A00;
                1Rt r28 = Fv3.A0V(20Y.A0G(r4, migColorScheme2.CD8()));
                ArrayList arrayListA0z3 = 001.A0z();
                arrayListA0z3.add(Fv5.A0g(1i4.A4V, 1zw.A07, (1Rt) null, 2HT.A0K, migColorScheme2));
                r0 = new 2IP(r28, (1S9) null, (1S9) null, (2JS) null, r86, r33, (5tT) null, (String) null, arrayListA0z3, false);
            } else {
                8f2 r6 = Fv4.A0D(uriA07, r109.A0D);
                ANS.A1A(r6, AbstractC1601L6u.A0K());
                r6.A28("MessageRepliesComponent");
                r6.A0f(36.0f);
                r6.A0S(36.0f);
                r0 = Fv5.A0C(r6);
            }
            arrayListA0z2.add(r0);
            Float fValueOf = Float.valueOf(1.0f);
            1Rt r88 = Fv6.A0V(2QL.A0Q(r5, (1S9) null, fValueOf, (Float) null, (Float) null), jA0E);
            ArrayList arrayListA0z4 = 001.A0z();
            String strA0I = 2ZT.A0I(r109, 2132020503);
            20V r38 = 20V.A08;
            2QF r36 = 2QF.A0B;
            MigColorScheme migColorScheme3 = this.A00;
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            5dD r31 = 1VA.A03;
            2QN r35 = 2QN.A04;
            arrayListA0z4.add(new 2QO(alignment, truncateAt, r31, (5nA) null, (1Rt) null, (2Qs) null, r35, r36, (5Dq) null, r38, migColorScheme3, (4Yd) null, (4Yc) null, strA0I, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
            String str5 = this.A02;
            if (str5 != null) {
                arrayListA0z4.add(new 2QO(alignment, truncateAt, r31, (5nA) null, Fv6.A0R(r5, 2J6.A06()), (2Qs) null, r35, 2QF.A0D, (5Dq) null, 20V.A04, migColorScheme3, (4Yd) null, (4Yc) null, 2ZT.A0J(r109, BidiFormatter.getInstance().unicodeWrap(str5), 2132020506), (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false));
            }
            arrayListA0z2.add(new 2IP(r88, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
            arrayListA0z.add(new 2JV(r81, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r86, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            1Rt r7 = 2QL.A0Q(r5, (1S9) null, fValueOf, (Float) null, (Float) null);
            boolean z = this.A0G;
            1Rt r34 = Fv6.A0S(r7, z ? 2J6.A0d(80) : ANS.A07());
            C6553NMb c6553NMb = new C6553NMb(r25, r11, str2, 5);
            long jA07 = ANS.A07();
            6C6 r29 = 8et.A0U;
            1PS r14 = r109.A0D;
            04s r8 = r14.A03.A01;
            XTE xte = r8.A06;
            boolean z2 = r8.A0O;
            boolean z3 = r8.A0g;
            Integer num = 0Rv.A00;
            8ek r9 = Fv3.A0b(r14);
            if (this.A0F && list.isEmpty()) {
                2JR r40 = 2JR.A03;
                1Rt r37 = Fv6.A0N(r5, 2J6.A0D());
                ArrayList arrayListA0z5 = 001.A0z();
                arrayListA0z5.add(new GVc((1Rt) null, 2HT.A02, this.A00, (Float) null));
                r1 = new 2IP(r37, (1S9) null, (1S9) null, (2JS) null, r86, r40, (5tT) null, (String) null, arrayListA0z5, false);
                str = "loading_state";
            } else {
                if (!this.A0E || !list.isEmpty()) {
                    if (list.isEmpty()) {
                        2JR r41 = 2JR.A03;
                        1Rt r39 = Fv6.A0N(r5, 2J6.A0D());
                        ArrayList arrayListA0z6 = 001.A0z();
                        arrayListA0z6.add(new 2QO(alignment, truncateAt, r31, (5nA) null, (1Rt) null, (2Qs) null, r35, 2QF.A0D, (5Dq) null, 20V.A04, this.A00, (4Yd) null, (4Yc) null, 2ZT.A0I(r9, 2132020502), (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                        r1 = new 2IP(r39, (1S9) null, (1S9) null, (2JS) null, r86, r41, (5tT) null, (String) null, arrayListA0z6, false);
                        str = "empty_state";
                    } else {
                        for (C2489Lcx c2489Lcx2 : list) {
                            String str6 = c2489Lcx2.A06;
                            2Qp r10 = C3419Lsl.A08;
                            fum fumVar = this.A09;
                            fum fumVar2 = this.A0B;
                            fum fumVar3 = this.A0A;
                            fum fumVar4 = this.A0C;
                            Function1 function1 = this.A07;
                            boolean zAreEqual = csz.areEqual(str6, str3);
                            C3419Lsl c3419Lsl = new C3419Lsl();
                            c3419Lsl.A01 = migColorScheme;
                            c3419Lsl.A00 = c2489Lcx2;
                            c3419Lsl.A03 = fumVar;
                            c3419Lsl.A05 = fumVar2;
                            c3419Lsl.A04 = fumVar3;
                            c3419Lsl.A06 = fumVar4;
                            c3419Lsl.A02 = function1;
                            c3419Lsl.A07 = zAreEqual;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            8ek.A02(c3419Lsl, r9, str6);
                        }
                        if (this.A05 != null) {
                            1Rt r310 = L8W.A00(Fv6.A0N(r5, jA0E), this, 25);
                            ArrayList arrayListA0z7 = 001.A0z();
                            arrayListA0z7.add(new 2QO(alignment, truncateAt, r31, (5nA) null, (1Rt) null, (2Qs) null, r35, r36, (5Dq) null, 20V.A04, migColorScheme, (4Yd) null, (4Yc) null, 2ZT.A0I(r9, 2132020505), (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                            8ek.A02(new 2IP(r310, (1S9) null, (1S9) null, (2JS) null, r86, (2JR) null, (5tT) null, (String) null, arrayListA0z7, false), r9, "load_more");
                        }
                    }
                    8er r12 = new 8er(r29, (6CF) null, (5yA) null, (9S6) null, (2Cj) null, r34, (2rI) null, (5pK) null, 9Pv.A0A(r14, xte, AbstractC1601L6u.A03(r14, 1, jA07), z2, z3), r9.A01, r25, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num, (List) null, (Function0) null, c6553NMb, (1X4) null, (1X4) null, true, true, true, true, false);
                    arrayList = arrayListA0z;
                    arrayList.add(r12);
                    if (z) {
                        1Rt r13 = AbstractC1603L6w.A0I(2QL.A06(2H1.A08(r5, 100.0f)), jA07);
                        ArrayList arrayListA0z8 = 001.A0z();
                        Function1 function2 = this.A08;
                        boolean z4 = this.A0D;
                        C2765LiD c2765LiD = new C2765LiD();
                        c2765LiD.A00 = migColorScheme;
                        c2765LiD.A01 = function2;
                        c2765LiD.A02 = z4;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z8.add(c2765LiD);
                        arrayList = arrayListA0z;
                        arrayList.add(new 2IP(r13, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z8, false));
                    }
                    return new 2IP(r98, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayList, false);
                }
                2JR r42 = 2JR.A03;
                1Rt r311 = Fv6.A0N(r5, 2J6.A0D());
                ArrayList arrayListA0z9 = 001.A0z();
                String strA0I2 = 2ZT.A0I(r9, 2132020504);
                20V r63 = 20V.A04;
                2QF r61 = 2QF.A0D;
                MigColorScheme migColorScheme4 = this.A00;
                arrayListA0z9.add(new 2QO(alignment, truncateAt, r31, (5nA) null, (1Rt) null, (2Qs) null, r35, r61, (5Dq) null, r63, migColorScheme4, (4Yd) null, (4Yc) null, strA0I2, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                if (this.A06 != null) {
                    arrayListA0z9.add(new Tix(new 2LP((1PS) null, (Function0) null, L8W.A03(this, 24)), 2H1.A0S(r5, Fv5.A0t()), 8fq.A02, migColorScheme4, 2ZT.A0I(r9, 2132020508), (CharSequence) null, true));
                }
                r1 = new 2IP(r311, (1S9) null, (1S9) null, (2JS) null, r86, r42, (5tT) null, (String) null, arrayListA0z9, false);
                str = "error_state";
            }
            8ek.A02(r1, r9, str);
            8er r15 = new 8er(r29, (6CF) null, (5yA) null, (9S6) null, (2Cj) null, r34, (2rI) null, (5pK) null, 9Pv.A0A(r14, xte, AbstractC1601L6u.A03(r14, 1, jA07), z2, z3), r9.A01, r25, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num, (List) null, (Function0) null, c6553NMb, (1X4) null, (1X4) null, true, true, true, true, false);
            arrayList = arrayListA0z;
            arrayList.add(r15);
            if (z) {
                1Rt r16 = AbstractC1603L6w.A0I(2QL.A06(2H1.A08(r5, 100.0f)), jA07);
                ArrayList arrayListA0z10 = 001.A0z();
                Function1 function3 = this.A08;
                boolean z5 = this.A0D;
                C2765LiD c2765LiD2 = new C2765LiD();
                c2765LiD2.A00 = migColorScheme;
                c2765LiD2.A01 = function3;
                c2765LiD2.A02 = z5;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z10.add(c2765LiD2);
                arrayList = arrayListA0z;
                arrayList.add(new 2IP(r16, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z10, false));
            }
            return new 2IP(r98, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayList, false);
        } catch (Throwable th) {
            r109.A07();
            throw th;
        }
    }
}
