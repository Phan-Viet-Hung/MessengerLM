package X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lgp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2679Lgp extends 1NX {
    public FbUserSession A00;
    public MigColorScheme A01;

    public 1Jx render(2Gk r44) {
        csz.A0q(r44, 0);
        2JR r38 = 2JR.A03;
        1Rt r32 = 2QL.A0C(2QL.A06(Fv3.A0T()), 1S9.A05(90.0f));
        ArrayList arrayListA0z = 001.A0z();
        String strA0I = 2ZT.A0I(r44, 2132030188);
        20V r12 = 20V.A02;
        2QF r10 = 2QF.A0B;
        2Qs r8 = 2Qs.A02;
        MigColorScheme migColorScheme = this.A01;
        arrayListA0z.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, r8, 2QN.A04, r10, (5Dq) null, r12, migColorScheme, (4Yd) null, (4Yc) null, strA0I, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
        return new 2JV(r32, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r38, (5tT) null, (String) null, arrayListA0z, false);
    }
}
