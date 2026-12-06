package X;

import android.net.Uri;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.threadview.params.ThreadViewParams;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KcG implements Runnable {
    public static final String __redex_internal_original_name = "ThreadCutoverViewOpenHelper$openE2EEBubbleAndCloseCutoverBubble$1$onSuccess$1";
    public final /* synthetic */ Uri A00;
    public final /* synthetic */ Bundle A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ JuT A03;

    public KcG(Uri uri, Bundle bundle, FbUserSession fbUserSession, JuT juT) {
        this.A03 = juT;
        this.A00 = uri;
        this.A02 = fbUserSession;
        this.A01 = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A03.A01(JuT.A00(this.A00, (ThreadViewParams) null), this.A01);
    }
}
