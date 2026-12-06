package X;

import android.net.Uri;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.threadview.params.ThreadViewParams;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KcH implements Runnable {
    public static final String __redex_internal_original_name = "ThreadCutoverViewOpenHelper$openE2EEThreadAndCloseOpenCutoverThread$1$onSuccess$1";
    public final /* synthetic */ Bundle A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ JuT A02;
    public final /* synthetic */ 1G5 A03;

    public KcH(Bundle bundle, FbUserSession fbUserSession, JuT juT, 1G5 r4) {
        this.A02 = juT;
        this.A03 = r4;
        this.A01 = fbUserSession;
        this.A00 = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A02.A01(JuT.A00((Uri) this.A03.element, (ThreadViewParams) null), this.A00);
    }
}
