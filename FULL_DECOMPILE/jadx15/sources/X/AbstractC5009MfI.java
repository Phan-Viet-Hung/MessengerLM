package X;

import android.net.Uri;
import android.provider.Settings;
import android.view.ViewOutlineProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: X.MfI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5009MfI {
    public static final Uri A00;
    public static final ViewOutlineProvider A01;
    public static final C4972Meg A02;

    static {
        Uri uriFor = Settings.Global.getUriFor("animator_duration_scale");
        csz.A0a(uriFor);
        A00 = uriFor;
        A02 = C4972Meg.A00;
        A01 = new L7W(6);
    }

    public static final 1NX A00(FbUserSession fbUserSession, MigColorScheme migColorScheme, String str, int i) {
        2sW r3;
        if (str != null && !QJX.A19(str)) {
            Uri uriA04 = null;
            try {
                uriA04 = 09E.A04(str);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            if (uriA04 != null) {
                if (i == 40) {
                    r3 = 2sV.A0B;
                } else {
                    int i2 = i * 3;
                    float f = i / 5.0f;
                    r3 = new 2sW(3.0f, 3.0f, f, i2 / 4.0f, 2.25f, i / 4, i, i2 / 8, i / 2, (i * 2) / 3);
                }
                List listSingletonList = Collections.singletonList(uriA04);
                2qm r18 = 2qm.A09;
                2sZ r16 = 2sZ.A02;
                return new 3OH((1Rt) null, r3, r16, r16, r18, r18, migColorScheme, (String) null, listSingletonList);
            }
        }
        return new QqW(fbUserSession, Fv7.A0X(1Rt.A02, i), 0.0f, 2132479402, 0);
    }
}
