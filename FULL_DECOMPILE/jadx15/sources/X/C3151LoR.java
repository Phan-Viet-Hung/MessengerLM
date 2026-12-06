package X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.LoR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3151LoR extends 1NX {
    public MigColorScheme A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public Function0 A07;
    public Function0 A08;
    public Function0 A09;
    public Function0 A0A;
    public boolean A0B;
    public boolean A0C;

    public 1Jx render(2Gk r110) {
        csz.A0q(r110, 0);
        r110.A09(-271211391, 0);
        try {
            1zx r3 = (1zx) C6566NMo.A05(r110, new Object[0], 121);
            r110.A07();
            2JS r13 = 2JS.A04;
            20X r4 = 1Rt.A02;
            1Rt r99 = 2H1.A02(r4);
            ArrayList arrayListA0z = 001.A0z();
            1Rt r1 = 2H1.A09(2H1.A02(2H1.A0U(r4, Fv5.A0l())), 2J6.A0C());
            Float fValueOf = Float.valueOf(0.0f);
            1Rt r68 = 2QL.A0Q(r1, (1S9) null, (Float) null, fValueOf, (Float) null);
            2JR r74 = 2JR.A08;
            ArrayList arrayListA0z2 = 001.A0z();
            MigColorScheme migColorScheme = this.A00;
            int iChD = migColorScheme.ChD();
            1PS r9 = r110.A0D;
            2KG r7 = 2KB.A04(r9);
            r7.A23(iChD);
            r7.A1X(r13);
            r7.A25(r3.A04(1tf.A01(r9.A0B) ? 1i4.A1u : 1i4.A1t));
            r7.A1I(new 2LP((1PS) null, (Function0) null, C6610NOh.A03(this, 157)));
            ANS.A18(r7, arrayListA0z2);
            ArrayList arrayListA0z3 = 001.A0z();
            String str = this.A02;
            20V r25 = 20V.A0D;
            2QF r23 = 2QF.A0B;
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            5dD r18 = 1VA.A03;
            2QN r22 = 2QN.A04;
            arrayListA0z3.add(new 2QO(alignment, truncateAt, r18, (5nA) null, (1Rt) null, (2Qs) null, r22, r23, (5Dq) null, r25, migColorScheme, (4Yd) null, (4Yc) null, str, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false));
            20V r48 = 20V.A04;
            2QF r46 = 2QF.A0D;
            arrayListA0z3.add(new 2QO(alignment, truncateAt, r18, (5nA) null, (1Rt) null, (2Qs) null, r22, r46, (5Dq) null, r48, migColorScheme, (4Yd) null, (4Yc) null, "AI scene", (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false));
            arrayListA0z2.add(new 2IP(r4, (1S9) null, (1S9) null, (2JS) null, r13, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            1Rt r50 = 2H1.A0D(r4, 2J6.A0K());
            ArrayList arrayListA0z4 = 001.A0z();
            if (this.A0B) {
                2KG r2 = 2KB.A04(r9);
                r2.A23(migColorScheme.ChD());
                r2.A1X(r13);
                r2.A25(r3.A04(1i4.A3r));
                r2.A1I(new 2LP((1PS) null, (Function0) null, C6610NOh.A03(this, 156)));
                Fv7.A1H(r2, arrayListA0z4);
            }
            arrayListA0z2.add(new 2IP(r50, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
            arrayListA0z.add(new 2JV(r68, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r13, r74, (5tT) null, (String) null, arrayListA0z2, false));
            long jA0H = 2J6.A0H();
            1Rt r89 = Fv6.A0Y(r4, 1S9.A06(jA0H), jA0H);
            ArrayList arrayListA0z5 = 001.A0z();
            arrayListA0z5.add(8eo.A00(r110, r4, (1S9) null, C6610NOh.A03(this, 153), -1, Integer.MIN_VALUE, 922746880, 50331648, 2J6.A0c(9.0f), 2J6.A06(), false, false, false, false, false));
            1Rt r79 = 2QL.A0Q(Fv6.A0W(r4, jA0H), (1S9) null, (Float) null, fValueOf, (Float) null);
            ArrayList arrayListA0z6 = 001.A0z();
            String str2 = this.A06;
            20V r26 = 20V.A07;
            MigColorScheme migColorScheme2 = this.A00;
            arrayListA0z6.add(new 2QO(alignment, truncateAt, r18, (5nA) null, (1Rt) null, (2Qs) null, r22, r23, (5Dq) null, r26, migColorScheme2, (4Yd) null, (4Yc) null, str2, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false));
            long jA09 = 2J6.A09();
            arrayListA0z6.add(new 2QO(alignment, truncateAt, r18, (5nA) null, ANS.A0P(r4, jA09), (2Qs) null, r22, r23, (5Dq) null, 20V.A02, migColorScheme2, (4Yd) null, (4Yc) null, this.A05, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
            if (this.A0C) {
                arrayListA0z6.add(new 2QO(alignment, truncateAt, r18, (5nA) null, ANS.A0P(r4, jA09), (2Qs) null, r22, r46, (5Dq) null, r48, migColorScheme2, (4Yd) null, (4Yc) null, 2ZT.A0I(r110, 2132036693), (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
            }
            arrayListA0z5.add(new 2IP(r79, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z6, false));
            1Rt r15 = 2QL.A0Q(Fv6.A0W(r4, jA09), (1S9) null, (Float) null, fValueOf, (Float) null);
            ArrayList arrayListA0z7 = 001.A0z();
            1Rt r19 = Fv6.A0M(r4, jA09);
            MigColorScheme migColorScheme3 = this.A00;
            String str3 = this.A03;
            2LP r5 = new 2LP((1PS) null, (Function0) null, C6610NOh.A03(this, 154));
            9A8 r111 = 9A8.A03;
            8fq r20 = 8fq.A02;
            arrayListA0z7.add(new GYs(r5, r19, r111, r20, migColorScheme3, str3, (CharSequence) null, true));
            String str4 = this.A04;
            if (str4 != null && this.A0A != null) {
                arrayListA0z7.add(new Tix(new 2LP((1PS) null, (Function0) null, C6610NOh.A03(this, 155)), (1Rt) null, r20, migColorScheme3, str4, (CharSequence) null, true));
            }
            arrayListA0z5.add(new 2IP(r15, (1S9) null, (1S9) null, (2JS) null, r13, (2JR) null, (5tT) null, (String) null, arrayListA0z7, false));
            arrayListA0z.add(new 2IP(r89, (1S9) null, (1S9) null, (2JS) null, r13, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false));
            return new 2IP(r99, (1S9) null, (1S9) null, (2JS) null, r13, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r110.A07();
            throw th;
        }
    }
}
