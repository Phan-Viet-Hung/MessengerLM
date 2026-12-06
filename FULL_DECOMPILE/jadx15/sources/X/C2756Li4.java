package X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.UserKey;
import com.facebook.user.profilepic.PicSquare;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Li4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2756Li4 extends 1NX {
    public FbUserSession A00;
    public GCq A01;
    public MigColorScheme A02;

    public 1Jx render(2Gk r49) {
        2JS r42 = Fv3.A0r(r49, 0);
        20X r3 = 1Rt.A02;
        1Rt r37 = 2H1.A0U(2H1.A09(r3, 2J6.A0L()), Fv5.A0m());
        ArrayList arrayListA0z = 001.A0z();
        GCq gCq = this.A01;
        UserKey userKey = gCq.A00;
        MigColorScheme migColorScheme = this.A02;
        FbUserSession fbUserSession = this.A00;
        String str = gCq.A02;
        2sW r20 = 2sV.A0B;
        2qm r22 = 2qm.A09;
        arrayListA0z.add(new 3HB(fbUserSession, (5nA) null, (1Rt) null, (5bq) null, r20, (2sZ) null, r22, r22, 2sY.A05, migColorScheme, userKey, (PicSquare) null, (5WY) null, (Long) null, str, "HomebaseChatConfirmationMemberRow", (int[]) null, 0, false, false, false));
        20V r13 = 20V.A09;
        2QF r11 = 2QF.A0B;
        2Qs r9 = 2Qs.A04;
        1Rt r8 = 2H1.A0H(2QL.A0Q(r3, (1S9) null, (Float) null, Float.valueOf(1.0f), (Float) null), Fv5.A0l());
        arrayListA0z.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, r8, r9, 2QN.A04, r11, (5Dq) null, r13, migColorScheme, (4Yd) null, (4Yc) null, str, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false));
        return new 2JV(r37, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r42, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
