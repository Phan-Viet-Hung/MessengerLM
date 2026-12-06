package X;

import android.R;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.LuX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3528LuX extends 1NX {
    public static final int[] A06 = {R.attr.state_selected};
    public final Drawable A00;
    public final FbUserSession A01;
    public final 1Rt A02;
    public final MigColorScheme A03;
    public final String A04;
    public final boolean A05;

    public C3528LuX(Drawable drawable, FbUserSession fbUserSession, 1Rt r3, MigColorScheme migColorScheme, String str, boolean z) {
        csz.A0n(fbUserSession);
        this.A01 = fbUserSession;
        this.A04 = str;
        this.A00 = drawable;
        this.A05 = z;
        this.A03 = migColorScheme;
        this.A02 = r3;
    }

    public 1Jx render(2Gk r31) {
        Drawable drawable;
        csz.A0q(r31, 0);
        boolean z = this.A05;
        if (z && (drawable = this.A00) != null) {
            drawable.setState(A06);
        }
        2JS r24 = 2JS.A04;
        1Rt r1 = this.A02;
        20X r10 = 1Rt.A02;
        1Rt r0 = Fv4.A0P(r10, 72.0f);
        String str = this.A04;
        1Rt r20 = r1.A00(Fv7.A0a(r0, str));
        ArrayList arrayListA0z = 001.A0z();
        2JS r14 = 2JS.A06;
        ArrayList arrayListA0z2 = 001.A0z();
        ANT.A0t(this.A00, 2H1.A0F(Fv5.A0W(r10, 2J6.A0N()), Fv6.A0t()), arrayListA0z2);
        arrayListA0z.add(new 2IP(r10, (1S9) null, (1S9) null, (2JS) null, r14, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        2Qm r2 = 2Qk.A04(r31.A0D, 0);
        r2.A0H();
        r2.A0p(4.0f);
        r2.A23();
        r2.A2Z(false);
        r2.A2T(str);
        r2.A2R(20V.A0A);
        r2.A2Q(z ? 2QF.A0B : 2QF.A0D);
        r2.A2S(this.A03);
        7Bt.A1M(r2, arrayListA0z);
        return new 2IP(r20, (1S9) null, (1S9) null, (2JS) null, r24, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
