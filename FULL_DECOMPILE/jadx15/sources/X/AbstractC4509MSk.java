package X;

import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.MSk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4509MSk {
    public static final 2JV A00(65P r44, 5Dq r45, MigColorScheme migColorScheme, Integer num, String str, int i, int i2, int i3) {
        csz.A0q(str, 1);
        csz.A0g(migColorScheme);
        2JS r42 = 2JS.A04;
        2JR r43 = 2JR.A03;
        20X r2 = 1Rt.A02;
        1Rt r3 = 2QL.A0Q(r2, (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null);
        long jA04 = Fv3.A04(i2);
        1Rt r37 = 20Y.A02(AbstractC5187MiX.A01(r44, i, Fv3.A03(AbstractC1600L6t.A01(i2))), Fv6.A0O(2H1.A0D(2H1.A09(r3, jA04), jA04), 2J6.A08()));
        ArrayList arrayListA0z = 001.A0z();
        if (num != null) {
            Drawable drawableA0C = AbstractC1601L6u.A0C(r44, num.intValue());
            drawableA0C.setTint(migColorScheme.FZ9(r45));
            Fv4.A0v(drawableA0C, Fv7.A0X(r2, i3), arrayListA0z);
        } else {
            String strA00 = AbstractC5002MfB.A00(str);
            arrayListA0z.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, (2Qs) null, 2QN.A04, r45, (5Dq) null, 20V.A0E, migColorScheme, (4Yd) null, (4Yc) null, strA00, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false));
        }
        return new 2JV(r37, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r42, r43, (5tT) null, (String) null, arrayListA0z, false);
    }
}
