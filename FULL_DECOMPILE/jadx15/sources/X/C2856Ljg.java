package X;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Ljg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2856Ljg extends 1NX {
    public float A00;
    public 1Rt A01;
    public Function0 A02;
    public boolean A03;

    public 1Jx render(2Gk r20) {
        csz.A0q(r20, 0);
        r20.A09(-1121060117, 0);
        try {
            Drawable drawableA06 = Fv6.A06(r20, C1617L7k.A04(r20, 38), new Object[0]);
            r20.A09(-1121060116, 0);
            GradientDrawable gradientDrawableA09 = Fv6.A09(r20, C1617L7k.A04(this, 37), new Object[]{Boolean.valueOf(this.A03)});
            20X r5 = 1Rt.A02;
            1Rt r1 = Fv4.A0V(Fv3.A0U(Fv6.A0V(2QL.A0Q(Fv8.A0P(20Y.A0J(r5, 2131430455), 44.0f), (1S9) null, (Float) null, ANR.A0i(), (Float) null), 2J6.A0O())), r20, 2132035998);
            1Rt r2 = this.A02 != null ? L8W.A00(r1, this, 43) : 20Y.A0B(20Y.A0C(20Y.A0f(20Y.A0e(r1, false), false), 0.5f));
            2JS r13 = 2JS.A04;
            2JR r14 = 2JR.A03;
            if (gradientDrawableA09 != null) {
                r2 = 20Y.A02(gradientDrawableA09, r2);
            }
            1Rt r8 = r2.A00(this.A01);
            ArrayList arrayListA0z = 001.A0z();
            if (drawableA06 != null) {
                Fv4.A0v(drawableA06, Fv7.A0X(r5, this.A00), arrayListA0z);
            }
            return new 2JV(r8, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r13, r14, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r20.A07();
            throw th;
        }
    }
}
