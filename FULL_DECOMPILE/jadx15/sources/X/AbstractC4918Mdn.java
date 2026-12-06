package X;

import android.app.Activity;
import android.text.SpannableString;
import android.view.Window;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* JADX INFO: renamed from: X.Mdn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4918Mdn {
    /* JADX WARN: Code duplicated, block: B:9:0x0029  */
    public static final 2Qk A00(FbUserSession fbUserSession, 1PS r4, MigColorScheme migColorScheme, SmX smX) {
        int i;
        1Xh r2 = 1XP.A00(fbUserSession);
        Object obj = r2.A0P.get();
        if (obj == null) {
            1Xh.A01(r2);
        }
        0BZ r3 = Fv7.A0J(r4.A0B);
        if (!"MP4B".equals(obj)) {
            i = "MP4C".equals(obj) ? 2132022056 : 2132022055;
        }
        r3.A02(r4.A0M(i));
        r3.A02(" ");
        r3.A04(smX, 33);
        SpannableString spannableStringA08 = Fv8.A08(r3, r4.A04().getString(2132022057));
        2Qm r1 = 2Qk.A04(r4, 0);
        Fv6.A1Q(r1, spannableStringA08);
        r1.A2S(migColorScheme);
        r1.A25();
        r1.A0j(10.0f);
        r1.A0l(10.0f);
        r1.A0I();
        r1.A1q("meta_verified_theme_header");
        return ANR.A0V(r1);
    }

    public static final void A01(Activity activity) {
        Window window = activity.getWindow();
        if (window != null) {
            window.addFlags(56);
        }
        1G9.A06(1EX.A01(), new YQM(activity, (5Bx) null, 12, 2000L), 1EX.A08());
    }
}
