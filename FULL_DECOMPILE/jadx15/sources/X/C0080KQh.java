package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.selfremediation.restrict.plugins.threadsettingsrow.RestrictThreadSettingsRow;
import com.facebook.user.model.User;

/* JADX INFO: renamed from: X.KQh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0080KQh implements Hn5 {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ 0YG A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ ThreadKey A03;
    public final /* synthetic */ ThreadSummary A04;
    public final /* synthetic */ K1k A05;
    public final /* synthetic */ User A06;

    public C0080KQh(Context context, 0YG r2, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, K1k k1k, User user) {
        this.A02 = fbUserSession;
        this.A05 = k1k;
        this.A06 = user;
        this.A03 = threadKey;
        this.A04 = threadSummary;
        this.A00 = context;
        this.A01 = r2;
    }

    public void EZj(boolean z) {
        if (z) {
            RestrictThreadSettingsRow.A01(this.A03, this.A04, this.A05, this.A06, false);
        }
    }

    public void F23() {
        ThreadSummary threadSummary = this.A04;
        if (threadSummary != null) {
            Jso jso = new Jso(this.A00, this.A01, this.A02, threadSummary);
            User user = this.A06;
            long jA07 = 7Bs.A07(user);
            jso.A00(new IqW(JHM.A0d, (JHI) null, this.A03, threadSummary.A1T, HqA.A0v(user), 176, jA07));
        }
    }
}
