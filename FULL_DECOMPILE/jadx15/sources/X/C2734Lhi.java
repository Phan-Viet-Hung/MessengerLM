package X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lhi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2734Lhi extends 1NX {
    public MigColorScheme A00;
    public String A01;

    public 1Jx render(2Gk r46) {
        csz.A0q(r46, 0);
        r46.A09(-572167841, 0);
        try {
            2mN r2 = 1QY.A08(new String[0]);
            float fA01 = Fv6.A01(r2, 2ae.A00);
            2mc.A00(r46, r2);
            20X r3 = Fv3.A0R(r46);
            1Rt r34 = 2H1.A0U(r3, Fv8.A0l());
            ArrayList arrayListA0z = 001.A0z();
            1Rt r9 = 4bK.A01(r46.A0D, 2Jv.A02(20Y.A0f(2QL.A0Q(2QL.A03(r3), (1S9) null, (Float) null, Float.valueOf(1.0f), (Float) null), true)), "user_transcription_transition_key");
            20V r14 = 20V.A0D;
            2Qs r10 = 2Qs.A07;
            String str = this.A01;
            2QN r11 = 2QN.A02;
            arrayListA0z.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.START, 1VA.A03, (5nA) null, r9, r10, r11, 2QF.A0D, (5Dq) null, r14, this.A00, (4Yd) null, (4Yc) null, str, (CharSequence) null, (CharSequence) null, 1.0f, fA01, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false));
            return new 2JV(r34, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r46.A07();
            throw th;
        }
    }
}
