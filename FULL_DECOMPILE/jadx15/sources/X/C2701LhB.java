package X;

import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LhB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2701LhB extends 1NX {
    public 1Rt A00;
    public Function1 A01;

    public 1Jx render(2Gk r44) {
        csz.A0q(r44, 0);
        r44.A09(-293420701, 0);
        try {
            Drawable drawableA07 = Fv6.A07(r44, C1618L7l.A04(r44, 81), new Object[0]);
            1Rt r32 = 2H1.A02(this.A00);
            2JR r38 = 2JR.A08;
            2JS r37 = 2JS.A04;
            ArrayList arrayListA0z = 001.A0z();
            String strA0I = 2ZT.A0I(r44, 2132018649);
            MGV mgv = MGV.A0b;
            arrayListA0z.add(new C3489Ltt(null, null, null, 1QN.A01, null, 1RT.A03, MGY.A2d, mgv, C4035M9g.A00(2J6.A0O()), strA0I, null, null, null, null, null, 0, 0, 0, false, false, false, false));
            1Rt r8 = C1612L7f.A00(20Y.A02(drawableA07, 2QL.A0Q(Fv4.A0S(1Rt.A02, 2J6.A0A()), (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null)), this, 108);
            2JR r13 = 2JR.A03;
            ArrayList arrayListA0z2 = 001.A0z();
            adx adxVar = adx.A0F;
            Integer num = 0Rv.A01;
            arrayListA0z2.add(new C3429Lsv(adxVar, null, EnumC4247MHw.SIZE_24, EnumC4249MHy.OUTLINE, null, num, 2ZT.A0I(r44, 2132037378), null, true));
            arrayListA0z.add(new 2IP(r8, (1S9) null, (1S9) null, (2JS) null, r37, r13, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2JV(r32, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r37, r38, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r44.A07();
            throw th;
        }
    }
}
