package X;

import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.TextUtils;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.LsP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3397LsP extends 1NX {
    public final int A00;
    public final FbUserSession A01;
    public final 1i4 A02;
    public final 1Rt A03;
    public final 2QF A04;
    public final MigColorScheme A05;
    public final String A06;

    public C3397LsP(FbUserSession fbUserSession, 1i4 r2, 1Rt r3, 2QF r4, MigColorScheme migColorScheme, String str, int i) {
        csz.A0n(fbUserSession);
        this.A01 = fbUserSession;
        this.A05 = migColorScheme;
        this.A02 = r2;
        this.A06 = str;
        this.A00 = i;
        this.A04 = r4;
        this.A03 = r3;
    }

    public 1Jx render(2Gk r37) {
        csz.A0q(r37, 0);
        1zx r4 = 4HX.A0I();
        1Rt r5 = this.A03;
        ArrayList arrayListA0z = 001.A0z();
        Drawable drawableA0B = r4.A0B(this.A02, this.A00);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_CROP;
        20X r9 = 1Rt.A02;
        Fv5.A19(drawableA0B, scaleType, 2QL.A04(Fv4.A0S(r9, 2J6.A0P())), arrayListA0z, true);
        1Rt r11 = 2QL.A04(2H1.A0y(r9, (1S9) null, (1S9) null, 1S9.A06(2J6.A0X()), 1S9.A06(2J6.A0U()), (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null));
        String str = this.A06;
        MigColorScheme migColorScheme = this.A05;
        20V r16 = 20V.A09;
        2QF r14 = this.A04;
        arrayListA0z.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, r11, (2Qs) null, 2QN.A04, r14, (5Dq) null, r16, migColorScheme, (4Yd) null, (4Yc) null, str, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false));
        return new 2JV(r5, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
