package X;

import android.graphics.drawable.GradientDrawable;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lhd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2729Lhd extends 1NX {
    public String A00;
    public Function0 A01;

    public 1Jx render(2Gk r51) {
        csz.A0q(r51, 0);
        int iA06 = AbstractC5346Mmq.A06(r51, MGY.A07, null);
        r51.A09(-2036738957, 0);
        try {
            GradientDrawable gradientDrawableA09 = Fv6.A09(r51, new Fzc(iA06, 13), new Object[]{Integer.valueOf(iA06)});
            2JS r34 = 2JS.A04;
            20X r0 = 1Rt.A02;
            1Rt r40 = 2H1.A0j(r0, Fv5.A0m(), Fv5.A0o());
            ArrayList arrayListA0z = 001.A0z();
            2JR r35 = 2JR.A03;
            1Rt r30 = 20Y.A02(gradientDrawableA09, Fv8.A0S(r0, 100));
            ArrayList arrayListA0z2 = 001.A0z();
            String str = this.A00;
            MGV mgv = MGV.A0Z;
            MGY mgy = MGY.A2d;
            1QN r11 = 1QN.A01;
            1RT r13 = 1RT.A03;
            GqK gqK = GqK.A00;
            arrayListA0z2.add(new C3489Ltt(null, null, null, r11, null, r13, mgy, mgv, gqK, str, null, null, null, null, null, 0, 0, 56, false, false, false, false));
            arrayListA0z.add(new 2IP(r30, (1S9) null, (1S9) null, (2JS) null, r34, r35, (5tT) null, (String) null, arrayListA0z2, false));
            String strA0I = 2ZT.A0I(r51, 2132039763);
            MGV mgv2 = MGV.A03;
            arrayListA0z.add(new C3489Ltt(null, null, Fvp.A01(AbstractC1603L6w.A0G(r0), this, 150), r11, null, r13, MGY.A1x, mgv2, gqK, strA0I, null, null, null, null, null, 0, 0, 0, false, false, false, false));
            return new 2IP(r40, (1S9) null, (1S9) null, (2JS) null, r34, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r51.A07();
            throw th;
        }
    }
}
