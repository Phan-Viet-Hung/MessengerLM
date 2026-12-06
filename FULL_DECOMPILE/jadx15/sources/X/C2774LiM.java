package X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* JADX INFO: renamed from: X.LiM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2774LiM extends 1NX {
    public FbUserSession A00;
    public MigColorScheme A01;
    public String A02;

    public 1Jx render(2Gk r34) {
        csz.A0q(r34, 0);
        String str = this.A02;
        1Rt r8 = 2Jv.A07(20Y.A0f(2Jv.A02(2H1.A0N(2QL.A04(1Rt.A02), 1S9.A05(-8.0f))), true), str);
        20V r13 = 20V.A03;
        2QF r11 = 2QF.A0B;
        MigColorScheme migColorScheme = this.A01;
        return new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, r8, (2Qs) null, 2QN.A04, r11, (5Dq) null, r13, migColorScheme, (4Yd) null, (4Yc) null, str, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false);
    }
}
