package X;

import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KbQ implements Runnable {
    public static final String __redex_internal_original_name = "ChatHeadsIntentDispatcher$sendChatHeadsIntentOnAppUIInitialized$1";
    public final /* synthetic */ Intent A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ 7dS A02;

    public KbQ(Intent intent, FbUserSession fbUserSession, 7dS r3) {
        this.A02 = r3;
        this.A01 = fbUserSession;
        this.A00 = intent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        7dS r2 = this.A02;
        7dS.A02(this.A00, this.A01, r2);
        r2.A00 = true;
    }
}
