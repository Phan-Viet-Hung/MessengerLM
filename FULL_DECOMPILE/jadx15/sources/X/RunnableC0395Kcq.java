package X;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* JADX INFO: renamed from: X.Kcq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0395Kcq implements Runnable {
    public static final String __redex_internal_original_name = "ThreadCutoverViewOpenHelper$openThreadViewForUserInChatHeadsUseNavigationApi$1$onSuccess$1";
    public final /* synthetic */ Bundle A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ JuT A02;
    public final /* synthetic */ ThreadKey A03;
    public final /* synthetic */ ThreadKey A04;
    public final /* synthetic */ String A05;

    public RunnableC0395Kcq(Bundle bundle, FbUserSession fbUserSession, JuT juT, ThreadKey threadKey, ThreadKey threadKey2, String str) {
        this.A02 = juT;
        this.A01 = fbUserSession;
        this.A03 = threadKey;
        this.A05 = str;
        this.A00 = bundle;
        this.A04 = threadKey2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        7dS r6 = this.A02.A06;
        FbUserSession fbUserSession = this.A01;
        Parcelable parcelable = this.A03;
        String str = this.A05;
        Bundle bundle = this.A00;
        Intent intentA00 = 7dS.A00(r6, "com.facebook.orca.chatheads.ACTION_POPUP_CHAT_HEAD");
        if (bundle != null) {
            intentA00.putExtras(bundle);
        }
        intentA00.putExtra(7Bq.A00(217), parcelable);
        intentA00.putExtra(000.A00(15), str);
        7dS.A01(intentA00, fbUserSession, r6);
        ThreadKey threadKey = this.A04;
        if (threadKey != null) {
            r6.A04(fbUserSession, threadKey, str);
        }
    }
}
