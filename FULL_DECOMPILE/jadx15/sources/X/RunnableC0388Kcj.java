package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.msys.advancedcrypto.threadsettings.AdvancedCryptoThreadOpener;
import com.facebook.messaging.threads.intents.SecretConversationUserThreadIntentHandler;

/* JADX INFO: renamed from: X.Kcj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0388Kcj implements Runnable {
    public static final String __redex_internal_original_name = "SecretConversationUserThreadIntentHandler$getIntent$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ 19I A02;
    public final /* synthetic */ SecretConversationUserThreadIntentHandler A03;
    public final /* synthetic */ String A04;

    public RunnableC0388Kcj(Context context, FbUserSession fbUserSession, 19I r3, SecretConversationUserThreadIntentHandler secretConversationUserThreadIntentHandler, String str) {
        this.A00 = context;
        this.A03 = secretConversationUserThreadIntentHandler;
        this.A01 = fbUserSession;
        this.A04 = str;
        this.A02 = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AdvancedCryptoThreadOpener advancedCryptoThreadOpener = (AdvancedCryptoThreadOpener) 19I.A0F(this.A02);
        Context context = this.A00;
        19I.A0H(this.A03.A00);
        advancedCryptoThreadOpener.A04(context, 7HF.A1Z, CwE.A00(this.A01, this.A04), (Long) null);
    }
}
