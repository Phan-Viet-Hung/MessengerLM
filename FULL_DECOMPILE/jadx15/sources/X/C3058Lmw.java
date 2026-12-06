package X;

import android.graphics.drawable.GradientDrawable;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lmw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3058Lmw extends 1NX {
    public long A00;
    public long A01;
    public 1Rt A02;
    public MGY A03;
    public MGY A04;
    public String A05;
    public boolean A06;

    public 1Jx render(2Gk r31) {
        1Rt r6;
        1Rt r5;
        csz.A0q(r31, 0);
        r31.A09(-1678185015, 0);
        try {
            GradientDrawable gradientDrawableA09 = Fv6.A09(r31, C6570NMs.A00(r31, this, 121), new Object[]{this.A03, 1S9.A06(this.A00), 1S9.A06(this.A01)});
            r31.A09(-1678185014, 0);
            GradientDrawable gradientDrawableA010 = Fv6.A09(r31, C6570NMs.A00(r31, this, 122), new Object[]{this.A04});
            String str = this.A05;
            if (str != null) {
                r5 = 1Rt.A02;
                r6 = 2Jv.A0B(20Y.A0f(2Jv.A02(Fv7.A0a(r5, str)), true), true);
            } else {
                r6 = 1Rt.A02;
                r5 = r6;
            }
            2JS r24 = 2JS.A04;
            2JR r25 = 2JR.A03;
            1Rt r2 = 20Y.A0O(20Y.A02(gradientDrawableA09, 20Y.A0K(this.A02, 2J6.A09())), Fv5.A0m());
            boolean z = this.A06;
            csz.A0f(r31);
            int iA06 = AbstractC5346Mmq.A06(r31, MGY.A3i, null);
            if (!z) {
                r2 = 20Y.A0H(r2, iA06);
            }
            1Rt r19 = r2.A00(r6);
            ArrayList arrayListA0z = 001.A0z();
            arrayListA0z.add(new 2JV(20Y.A02(gradientDrawableA010, 2H1.A08(2H1.A03(r5, 50.0f), 25.0f)), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
            return new 2JV(r19, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r24, r25, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r31.A07();
            throw th;
        }
    }
}
