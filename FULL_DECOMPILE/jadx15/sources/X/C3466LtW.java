package X;

import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.LtW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3466LtW extends 1NX {
    public long A00;
    public long A01;
    public long A02;
    public 1Rt A03;
    public 2JR A04;
    public MGY A05;
    public MGY A06;
    public MGY A07;
    public MGV A08;
    public CharSequence A09;
    public Function0 A0A;
    public Function0 A0B;

    private final 2JV A03(Drawable drawable) {
        20X r1 = 1Rt.A02;
        Float fValueOf = Float.valueOf(0.0f);
        1Rt r2 = 2QR.A07(Fv8.A0W(20Y.A0O(2QL.A03(20Y.A02(drawable, 2QL.A0Q(r1, (1S9) null, fValueOf, fValueOf, (Float) null))), Fv5.A0u()), 2J6.A0E(), 2J6.A08()), C6612NOj.A03(this, 93), 0.0f, 0.0f);
        2JR r9 = this.A04;
        2JS r38 = 2JS.A04;
        1Rt r33 = r2.A00(this.A03);
        ArrayList arrayListA0z = 001.A0z();
        CharSequence charSequence = this.A09;
        MGV mgv = this.A08;
        MGY mgy = this.A07;
        arrayListA0z.add(new C3489Ltt(null, null, null, 1QN.A07, null, 1RT.A03, mgy, mgv, new C4035M9g(this.A02, this.A01), charSequence, null, null, null, null, null, 1, 0, 0, false, false, false, false));
        return new 2JV(r33, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r38, r9, (5tT) null, (String) null, arrayListA0z, false);
    }

    public 1Jx render(2Gk r13) {
        csz.A0q(r13, 0);
        MGY mgy = this.A05;
        int iA06 = AbstractC5346Mmq.A06(r13, mgy, null);
        MGY mgy2 = this.A06;
        int iA07 = AbstractC5346Mmq.A06(r13, mgy2, null);
        r13.A09(-1307960752, 0);
        try {
            Drawable drawableA07 = Fv6.A07(r13, new NMM(this, iA07, r13, iA06, 8), new Object[]{mgy, mgy2});
            if (this.A0A == null) {
                return A03(drawableA07);
            }
            2JV r4 = A03(drawableA07);
            Integer num = 0Rv.A01;
            return AbstractC1600L6t.A0c(r4, Fv7.A0a(1Rt.A02, this.A09), new Y8J(num, 0Rv.A00, num), C6612NOj.A03(this, 94), null);
        } catch (Throwable th) {
            r13.A07();
            throw th;
        }
    }
}
