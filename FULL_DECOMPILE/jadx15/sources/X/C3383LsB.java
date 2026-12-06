package X;

import android.graphics.drawable.Drawable;
import com.facebook.fds.text.FDSText;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LsB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3383LsB extends 1NX {
    public static final 5Hc A06 = 5Hc.A0R;
    public float A00;
    public float A01;
    public List A02;
    public Function1 A03;
    public boolean A04;
    public boolean A05;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:24:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c7 A[LOOP:0: B:22:0x00b1->B:28:0x00c7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:45:0x00bf A[SYNTHETIC] */
    public 1Jx render(2Gk r67) throws 0S4 {
        20X r2;
        1Rt r0;
        1Rt r1;
        2JS r41;
        2JR r42;
        ArrayList arrayListA0z;
        int i;
        2IP r4;
        int i2;
        1PS r3 = Fv3.A0N(r67);
        int iA01 = (Fv5.A01(1js.A0M, r3) & 16777215) | (Dhl.A00((int) (((r3.A04().getConfiguration().uiMode & 48) == 32 ? 0.5f : 0.7f) * 255.0f)) << 24);
        int iA02 = Fv5.A01(1js.A0H, r3);
        r67.A09(1409773100, 0);
        try {
            List list = this.A02;
            List listA15 = Fv6.A15(r67, new NMM(this, iA01, r67, iA02, 5), new Object[]{7Bs.A0i(list), Integer.valueOf(iA01), Integer.valueOf(iA02)});
            if (list.isEmpty()) {
                return null;
            }
            String strA0I = 2ZT.A0I(r67, 2132038414);
            boolean z = this.A04;
            float f = z ? 4.0f : 12.0f;
            float f2 = z ? 0.0f : 8.0f;
            if (z) {
                boolean z2 = this.A05;
                r2 = 1Rt.A02;
                if (z2) {
                    r1 = 2QL.A0Q(r2, (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null);
                } else {
                    long jA0U = 2J6.A0U();
                    long jA07 = ANS.A07();
                    r0 = 2QL.A0L(r2, 1S9.A06(jA07), 1S9.A06(jA07), 1S9.A06(jA0U));
                }
                r41 = 2JS.A04;
                1Rt r56 = 20Y.A0c(2H1.A0R(r1, Fv7.A0w(f2)), false);
                ArrayList arrayListA0z2 = 001.A0z();
                r42 = 2JR.A03;
                1Rt r36 = 20Y.A0c(r2, false);
                arrayListA0z = 001.A0z();
                i = 0;
                for (Object obj : list) {
                    i2 = i + 1;
                    if (i < 0) {
                        3Bc.A0L();
                        throw 0S4.createAndThrow();
                    }
                    String str = (String) obj;
                    Drawable drawable = (Drawable) listA15.get(i);
                    Function1 function1 = this.A03;
                    1Rt r25 = AbstractC1602L6v.A0Z(drawable, r2, 2J6.A0Q());
                    ArrayList arrayListA0z3 = 001.A0z();
                    long jA0Z = 2J6.A0Z();
                    arrayListA0z3.add(new C3559Lv2(null, 1zw.A07, null, null, str, null, str, null, jA0Z, jA0Z));
                    2IP r14 = new 2IP(r25, (1S9) null, (1S9) null, (2JS) null, r41, r42, (5tT) null, (String) null, arrayListA0z3, false);
                    1Rt r26 = Fv6.A0O(r2, 2J6.A0S());
                    ArrayList arrayListA0z4 = 001.A0z();
                    arrayListA0z4.add(C5208Mjk.A00(new C5087Mgl(0SF.A0o(str, ", ", strA0I), new NOZ(str, 14, function1)), r14, r67, jA0Z));
                    arrayListA0z.add(new 2JV(r26, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
                    i = i2;
                }
                arrayListA0z2.add(new 2JV(r36, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r41, r42, (5tT) null, (String) null, arrayListA0z, false));
                arrayListA0z2.add(new 2JV(Fv6.A0J(r2, f), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                1Rt r43 = 2Jv.A01(r2);
                ArrayList arrayListA0z5 = 001.A0z();
                arrayListA0z5.add(new FDSText(1js.A2C, null, A06, null, new C2496Ld7(null, null, 2Qs.A02, null, null, null, 1, 516031, 0L, false, false), strA0I));
                arrayListA0z2.add(new 2JV(r43, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false));
                r4 = new 2IP(r56, (1S9) null, (1S9) null, (2JS) null, r41, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
                if (z || !this.A05) {
                    return r4;
                }
                1Rt r6 = 2QL.A0V(2QL.A06(r2), (Float) null, Float.valueOf(50.0f));
                long jA08 = ANS.A07();
                1Rt r24 = 20Y.A0c(2QL.A0L(r6, 1S9.A06(jA08), 1S9.A06(jA08), Fv6.A0r()), false);
                ArrayList arrayListA0z6 = 001.A0z();
                arrayListA0z6.add(new 2JV(Fv6.A0J(r2, (this.A01 / 2.0f) + 28.0f), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                arrayListA0z6.add(r4);
                return new 2IP(r24, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z6, false);
            }
            float f3 = (this.A00 / 2.0f) + (this.A01 / 2.0f) + 28.0f;
            r2 = 1Rt.A02;
            r0 = AbstractC1603L6w.A0N(r2, ANS.A07(), Fv3.A03(f3));
            r1 = 2QL.A06(r0);
            r41 = 2JS.A04;
            1Rt r57 = 20Y.A0c(2H1.A0R(r1, Fv7.A0w(f2)), false);
            ArrayList arrayListA0z7 = 001.A0z();
            r42 = 2JR.A03;
            1Rt r37 = 20Y.A0c(r2, false);
            arrayListA0z = 001.A0z();
            i = 0;
            while (r18.hasNext()) {
                i2 = i + 1;
                if (i < 0) {
                    3Bc.A0L();
                    throw 0S4.createAndThrow();
                }
                String str2 = (String) obj;
                Drawable drawable2 = (Drawable) listA15.get(i);
                Function1 function2 = this.A03;
                1Rt r27 = AbstractC1602L6v.A0Z(drawable2, r2, 2J6.A0Q());
                ArrayList arrayListA0z8 = 001.A0z();
                long jA0Z2 = 2J6.A0Z();
                arrayListA0z8.add(new C3559Lv2(null, 1zw.A07, null, null, str2, null, str2, null, jA0Z2, jA0Z2));
                2IP r15 = new 2IP(r27, (1S9) null, (1S9) null, (2JS) null, r41, r42, (5tT) null, (String) null, arrayListA0z8, false);
                1Rt r28 = Fv6.A0O(r2, 2J6.A0S());
                ArrayList arrayListA0z9 = 001.A0z();
                arrayListA0z9.add(C5208Mjk.A00(new C5087Mgl(0SF.A0o(str2, ", ", strA0I), new NOZ(str2, 14, function2)), r15, r67, jA0Z2));
                arrayListA0z.add(new 2JV(r28, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z9, false));
                i = i2;
            }
            arrayListA0z7.add(new 2JV(r37, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r41, r42, (5tT) null, (String) null, arrayListA0z, false));
            arrayListA0z7.add(new 2JV(Fv6.A0J(r2, f), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
            1Rt r44 = 2Jv.A01(r2);
            ArrayList arrayListA0z10 = 001.A0z();
            arrayListA0z10.add(new FDSText(1js.A2C, null, A06, null, new C2496Ld7(null, null, 2Qs.A02, null, null, null, 1, 516031, 0L, false, false), strA0I));
            arrayListA0z7.add(new 2JV(r44, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z10, false));
            r4 = new 2IP(r57, (1S9) null, (1S9) null, (2JS) null, r41, (2JR) null, (5tT) null, (String) null, arrayListA0z7, false);
            if (z) {
            }
            return r4;
        } catch (Throwable th) {
            r67.A07();
            throw th;
        }
    }
}
