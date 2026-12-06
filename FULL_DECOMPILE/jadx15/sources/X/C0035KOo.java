package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* JADX INFO: renamed from: X.KOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0035KOo implements InterfaceC0808Kpy {
    public final Context A00;
    public final ThreadKey A01;

    public C0035KOo(Jzf jzf) {
        this.A00 = jzf.A00;
        this.A01 = jzf.A0C.A01;
    }

    @Override // X.InterfaceC0808Kpy
    public void EER(FbUserSession fbUserSession, JGK jgk) {
        csz.A0n(fbUserSession);
        190.A03(115677);
        Jxi.A00(fbUserSession, this.A01).A07(fbUserSession, jgk, (Integer) null, (String) null, (String) null);
    }

    @Override // X.InterfaceC0808Kpy
    public void EES(FbUserSession fbUserSession, JGK jgk, String str) {
        csz.A0n(fbUserSession);
        csz.A0o(jgk);
        190.A03(115677);
        Jxi.A00(fbUserSession, this.A01).A07(fbUserSession, jgk, (Integer) null, str, (String) null);
    }

    @Override // X.InterfaceC0808Kpy
    public void EET(FbUserSession fbUserSession, JGK jgk, String str, int i) {
        190.A03(115677);
        Jxi.A00(fbUserSession, this.A01).A07(fbUserSession, jgk, Integer.valueOf(i), "thread_settings_row", str);
    }
}
