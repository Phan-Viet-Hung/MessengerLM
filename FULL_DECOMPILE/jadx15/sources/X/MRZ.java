package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MRZ {
    public static final 5K9 A00(Context context, FbUserSession fbUserSession, String str) {
        csz.A0n(context);
        Object objA00 = 02u.A00(context, 5VZ.class);
        if (objA00 == null) {
            return null;
        }
        return new 5K9(new 51x(context, fbUserSession, new HY9(objA00, 2)), str);
    }
}
