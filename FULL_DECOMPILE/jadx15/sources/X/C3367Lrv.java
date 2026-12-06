package X;

import android.content.Context;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lrv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3367Lrv extends 1NX {
    public static final long A05;
    public static final long A06;
    public static final long A07;
    public static final long A08;
    public int A00;
    public emx A01;
    public CharSequence A02;
    public String A03;
    public Function0 A04;

    static {
        long jA08 = 2J6.A08();
        A05 = jA08;
        A06 = 2J6.A0E();
        A07 = 2J6.A09();
        A08 = jA08;
    }

    public 1Jx render(2Gk r24) {
        1k9 r5;
        int iA04;
        csz.A0q(r24, 0);
        String strA0I = 2ZT.A0I(r24, this.A00);
        r24.A09(982064695, 0);
        try {
            2Vu r6 = Fv5.A0H(r24, C6566NMo.A07(47));
            2JS r15 = 2JS.A04;
            2JR r16 = 2JR.A03;
            20X r7 = 1Rt.A02;
            1Rt r1 = 20Y.A0W(C6610NOh.A00(r7, this, 49), C6610NOh.A03(r6, 50));
            Float fA0i = ANR.A0i();
            1Rt r8 = 20Y.A0N(Fv6.A0e(2QL.A0R(2QL.A0Q(r1, (1S9) null, fA0i, fA0i, (Float) null), r15), 1S9.A06(A06), A07), 1S9.A06(A08));
            boolean zA1X = 4HX.A1X(r6);
            C4850Mch c4850Mch = this.A01.A0O;
            if (zA1X) {
                1js r2 = 1js.A1X;
                Context context = c4850Mch.A00;
                r5 = 1k7.A02;
                iA04 = r5.A04(context, r2);
            } else {
                1js r3 = 1js.A1R;
                Context context2 = c4850Mch.A00;
                r5 = 1k7.A02;
                iA04 = r5.A04(context2, r3);
            }
            long j = A05;
            1PS r9 = r24.A0D;
            1Rt r4 = Fv3.A0U(20Y.A02(C5329MmZ.A00(null, AbstractC1602L6v.A0B(r9, j), iA04, 0), r8));
            CharSequence charSequence = this.A02;
            if (charSequence == null) {
                charSequence = strA0I;
            }
            1Rt r10 = 2Jv.A07(r4, charSequence);
            String str = this.A03;
            1Rt r11 = r10.A00(str != null ? 20Y.A0R(r7, str) : null);
            ArrayList arrayListA0z = 001.A0z();
            arrayListA0z.add(8hY.A0D(AbstractC1602L6v.A0N(r9.A0B, 4MF.A01(r9), MEL.BUTTON2), r24, strA0I, r5.A04(this.A01.A0O.A00, 1js.A1Y), 2J6.A05()));
            return new 2JV(r11, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r15, r16, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r24.A07();
            throw th;
        }
    }
}
