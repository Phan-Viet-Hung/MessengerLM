package X;

import android.graphics.drawable.Drawable;
import android.view.ViewOutlineProvider;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lss, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3426Lss extends 1NX {
    public static final long A08;
    public static final long A09 = 2J6.A0J();
    public static final long A0A;
    public static final long A0B;
    public 1Rt A00;
    public N67 A01;
    public MGY A02;
    public CharSequence A03;
    public Function0 A04;
    public Function0 A05;
    public Function1 A06;
    public boolean A07;

    static {
        long jA09 = 2J6.A09();
        A0A = jA09;
        A08 = 2J6.A0d(1);
        A0B = jA09;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0041  */
    public 1Jx render(2Gk r44) {
        MGV mgv;
        MGY mgy;
        MGY mgy2;
        boolean z;
        boolean z2;
        Function0 function0;
        csz.A0q(r44, 0);
        N67 n67 = this.A01;
        String str = n67.A02;
        if (str == null || (function0 = this.A04) == null || !18m.A1b(function0)) {
            str = n67.A04;
        }
        float fA00 = Fv3.A00(r44, A09);
        MGY mgy3 = this.A02;
        boolean z3 = this.A07;
        if (z3) {
            mgv = MGV.A02;
            mgy = MGY.A2d;
            mgy2 = MGY.A1n;
            z = true;
        } else {
            mgv = MGV.A0A;
            mgy = MGY.A2p;
            mgy2 = MGY.A0C;
            z = false;
        }
        Integer numA0N = mgy3 != null ? AbstractC5346Mmq.A0N(r44, mgy3, null) : null;
        int iA06 = AbstractC5346Mmq.A06(r44, mgy2, null);
        int iFzs = z ? 1 : r44.Fzs(A08);
        if (numA0N != null) {
            z2 = z3;
        }
        r44.A09(1648174934, 0);
        try {
            Drawable drawableA00 = AbstractC5189MiZ.A00(r44, new NLF(numA0N, fA00, iA06, iFzs, 1, z2), new Object[]{Float.valueOf(fA00), numA0N, Integer.valueOf(iA06), Integer.valueOf(iFzs), Boolean.valueOf(z2)});
            2JS r37 = 2JS.A04;
            2JR r38 = 2JR.A03;
            1Rt r10 = this.A00;
            long j = A0B;
            1Rt r33 = 2QR.A04(Fv4.A0M(ViewOutlineProvider.BACKGROUND, 20Y.A0d(20Y.A02(drawableA00, Fv6.A0e(r10, 1S9.A06(j), A0A)), true)), new Fvp(this, 136));
            ArrayList arrayListA0z = 001.A0z();
            1QN r14 = 1QN.A01;
            20X r1 = 1Rt.A02;
            arrayListA0z.add(new C3489Ltt(null, null, Fv6.A0O(r1, j), r14, null, 1RT.A03, mgy, mgv, GqK.A00, str, null, null, null, null, null, 1, 0, 0, false, false, false, false));
            2IP r6 = new 2IP(r33, (1S9) null, (1S9) null, (2JS) null, r37, r38, (5tT) null, (String) null, arrayListA0z, false);
            if (this.A06 == null) {
                return r6;
            }
            Integer num = 0Rv.A00;
            Integer num2 = 0Rv.A01;
            Y8J y8j = new Y8J(num, num2, num2);
            Fvp fvp = new Fvp(this, 135);
            1Rt r3 = Fv7.A0a(r1, str);
            CharSequence charSequence = this.A03;
            if (charSequence != null) {
                r3 = Fv7.A0b(r3, new Fvp(charSequence, 137));
            }
            return AbstractC1600L6t.A0c(r6, r3, y8j, fvp, null);
        } catch (Throwable th) {
            r44.A07();
            throw th;
        }
    }
}
