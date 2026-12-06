package X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aiagent.plugins.core.threadsettings.OpenHatchAction;

/* JADX INFO: renamed from: X.KWq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0240KWq implements InterfaceC0714KoR {
    public final /* synthetic */ OpenHatchAction A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ String A02;

    public C0240KWq(OpenHatchAction openHatchAction, String str, String str2) {
        this.A00 = openHatchAction;
        this.A01 = str;
        this.A02 = str2;
    }

    @Override // X.InterfaceC0714KoR
    public final void onClick(View view) {
        csz.A0n(view);
        Context contextA08 = 18l.A08(view);
        FbUserSession fbUserSession = this.A00.A01;
        String str = this.A01;
        String str2 = this.A02;
        JWB.A00(contextA08, fbUserSession, 6WG.A0r, 4uX.A0L, str, str2, "messenger", "thread_settings");
    }
}
