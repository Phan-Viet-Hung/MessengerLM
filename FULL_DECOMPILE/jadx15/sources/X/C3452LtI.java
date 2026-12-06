package X;

import android.graphics.drawable.GradientDrawable;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LtI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3452LtI extends 1NX {
    public final int A00;
    public final int A01;
    public final C2403LbQ A02;
    public final Function1 A03;
    public final boolean A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final 1Rt A08;
    public final 20V A09;
    public final MigColorScheme A0A;

    public C3452LtI(1Rt r1, 20V r2, C2403LbQ c2403LbQ, MigColorScheme migColorScheme, Function1 function1, int i, int i2, int i3, int i4, int i5, boolean z) {
        csz.A0n(c2403LbQ);
        csz.A0i(migColorScheme);
        csz.A0d(r1);
        this.A02 = c2403LbQ;
        this.A07 = i;
        this.A05 = i2;
        this.A09 = r2;
        this.A04 = z;
        this.A0A = migColorScheme;
        this.A00 = i3;
        this.A03 = function1;
        this.A06 = i4;
        this.A01 = i5;
        this.A08 = r1;
    }

    public 1Jx render(2Gk r62) {
        csz.A0q(r62, 0);
        r62.A09(2012299980, 0);
        try {
            C2403LbQ c2403LbQ = this.A02;
            GradientDrawable gradientDrawableA09 = Fv6.A09(r62, C1629L7w.A03(this, 124), new Object[]{c2403LbQ});
            MigColorScheme migColorScheme = this.A0A;
            int iAtU = migColorScheme.AtU();
            r62.A09(2012299981, 0);
            boolean z = this.A04;
            GradientDrawable gradientDrawableA010 = Fv6.A09(r62, L7X.A00(this, iAtU, 13), new Object[]{Boolean.valueOf(z), Integer.valueOf(iAtU), Integer.valueOf(this.A01)});
            r62.A09(2012299982, 0);
            Function1 function1A02 = C6614NOl.A02(r62, this, 122);
            String strA0I = 2ZT.A0I(r62, c2403LbQ.A00);
            2JS r45 = 2JS.A04;
            2JR r46 = 2JR.A03;
            1Rt r3 = Fv6.A0K(this.A08, this.A05);
            if (this.A03 != null) {
                r3 = 20Y.A0T(Fv3.A0U(20Y.A0g(2Jv.A07(r3, strA0I), z)), function1A02);
            }
            ArrayList arrayListA0z = 001.A0z();
            20X r8 = 1Rt.A02;
            int i = this.A07;
            1Rt r51 = 20Y.A02(gradientDrawableA010, Fv7.A0X(r8, this.A06 + i));
            ArrayList arrayListA0z2 = 001.A0z();
            1Rt r41 = 20Y.A02(gradientDrawableA09, Fv7.A0X(r8, i));
            ArrayList arrayListA0z3 = 001.A0z();
            String str = c2403LbQ.A01;
            20V r1 = this.A09;
            2QF r19 = 2QF.A0B;
            arrayListA0z3.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, 2Qs.A02, 2QN.A04, r19, (5Dq) null, r1, migColorScheme, (4Yd) null, (4Yc) null, str, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
            arrayListA0z2.add(new 2IP(r41, (1S9) null, (1S9) null, (2JS) null, r45, r46, (5tT) null, (String) null, arrayListA0z3, false));
            arrayListA0z.add(new 2IP(r51, (1S9) null, (1S9) null, (2JS) null, r45, r46, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2IP(r3, (1S9) null, (1S9) null, (2JS) null, r45, r46, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r62.A07();
            throw th;
        }
    }
}
