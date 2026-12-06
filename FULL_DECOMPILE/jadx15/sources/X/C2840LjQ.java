package X;

import android.graphics.drawable.GradientDrawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.LjQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2840LjQ extends 1NX {
    public float A00;
    public FbUserSession A01;
    public 1Jx A02;
    public String A03;

    public 1Jx render(2Gk r47) {
        int[] iArr;
        csz.A0q(r47, 0);
        FbUserSession fbUserSession = this.A01;
        boolean zA1Y = 18k.A1Y(1B2.A06(), 72339588705750197L);
        02y[] r16 = Fv9.A1b();
        2JR r34 = 2JR.A03;
        2JS r15 = 2JS.A04;
        20X r6 = 1Rt.A02;
        2ZX r9 = 2ZX.A02;
        1Rt r2 = 2QL.A0E(2QL.A0U(r6, r9), Fv8.A0o());
        1PS r3 = r47.A0D;
        boolean zA03 = 1k7.A03(r3.A0B);
        csz.A0q(fbUserSession, 0);
        if (MobileConfigUnsafeContext.A09(72339588705750197L)) {
            int i = -2236423;
            int i2 = -263425;
            int i3 = -1773058;
            if (zA03) {
                i = -14736832;
                i2 = -14468469;
                i3 = -14667956;
            }
            iArr = new int[]{i, i2, i3};
        } else {
            iArr = new int[]{-13131021, -11340074};
        }
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, iArr);
        gradientDrawable.setShape(0);
        1Rt r29 = 2Jv.A07(20Y.A02(gradientDrawable, r2), this.A03);
        ArrayList arrayListA0z = 001.A0z();
        if (!zA1Y) {
            float f = this.A00;
            float f2 = f > 0.6f ? 0.27f : ((0.6f - f) / (2.0f * f)) + ((0.27f * f) / 0.6f);
            1Rt r36 = 2QL.A02(Fv5.A0Q(2QL.A0U(r6, r9), 100.0f));
            ArrayList arrayListA0z2 = 001.A0z();
            arrayListA0z2.add(new 2JV(2QL.A0Q(r6, (1S9) null, Float.valueOf((1.0f - f2) / f2), (Float) null, (Float) null), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
            arrayListA0z2.add(new 2JV(Fv5.A0R(2H1.A08(AbstractC5343Mmn.A0F(1js.A2j, r3, r6), 100.0f), 1.0f), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
            GradientDrawable gradientDrawableA08 = Fv6.A08(orientation, 1934936044, 1930983410);
            gradientDrawableA08.setShape(0);
            arrayListA0z2.add(new 2IP(2QL.A0Q(2H1.A08(20Y.A02(gradientDrawableA08, r6), 100.0f), (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
            arrayListA0z.add(new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            C3719Lxe c3719Lxe = new C3719Lxe();
            C2554Led c2554Led = new C2554Led(c3719Lxe, r3, 0);
            c2554Led.A00 = c3719Lxe;
            c2554Led.A01 = r3;
            c2554Led.A1k(r9);
            c2554Led.A1X(r15);
            c2554Led.A0O(0.6f);
            if (f > 0.6f) {
                c2554Led.A0T(100.0f);
            } else {
                c2554Led.A0g(100.0f);
            }
            c2554Led.A0B();
            C3719Lxe c3719Lxe2 = c2554Led.A00;
            csz.A0a(c3719Lxe2);
            arrayListA0z.add(c3719Lxe2);
        }
        1Jx r0 = this.A02;
        if (r0 != null) {
            arrayListA0z.add(r0);
        }
        return Fv3.A0Y(new 2IP(r29, (1S9) null, (1S9) null, (2JS) null, r15, r34, (5tT) null, (String) null, arrayListA0z, false), (02y[]) null, r16);
    }
}
