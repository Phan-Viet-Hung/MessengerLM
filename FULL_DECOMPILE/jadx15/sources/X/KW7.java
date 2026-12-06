package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.UserKey;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KW7 implements Hm9 {
    public 0YG A00;
    public FbUserSession A01;
    public ThreadKey A02;

    public void Dis(Context context, Bwn bwn) {
        csz.A0n(context);
        csz.A0o(bwn);
        if (bwn.Aue() != Avf.A0G || this.A00 == null) {
            return;
        }
        ThreadKey threadKey = this.A02;
        if (ThreadKey.A0y(threadKey)) {
            4HX.A0N().A00(context, this.A01, UserKey.A00(4HW.A0q(threadKey))).A02(new KKV(this, 1));
        }
    }
}
