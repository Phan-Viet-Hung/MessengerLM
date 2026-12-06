package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.HashMap;

/* JADX INFO: renamed from: X.Med, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4969Med {
    public static final Uuq A00 = new Uuq();

    public static final HashMap A00(Context context, FbUserSession fbUserSession, FbSharedPreferences fbSharedPreferences, String str, String str2) {
        Uuq uuq = A00;
        4HX.A1O(fbUserSession, context, fbSharedPreferences);
        return uuq.A03(context, fbUserSession, fbSharedPreferences, str, str2, L74.A00.A02());
    }
}
