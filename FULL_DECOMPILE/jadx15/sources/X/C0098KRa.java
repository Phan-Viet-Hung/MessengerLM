package X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Set;

/* JADX INFO: renamed from: X.KRa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0098KRa implements 60H {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ InterfaceC0617Kmi A01;
    public final /* synthetic */ Jtj A02;

    public C0098KRa(FbUserSession fbUserSession, InterfaceC0617Kmi interfaceC0617Kmi, Jtj jtj) {
        this.A02 = jtj;
        this.A00 = fbUserSession;
        this.A01 = interfaceC0617Kmi;
    }

    public final void F8S(Set set) {
        if (set.contains("notification_settings")) {
            Jtj jtj = this.A02;
            jtj.A01(this.A00, C0606Klx.A01(this.A01, jtj, 82));
        }
    }

    public /* synthetic */ void F8T(Set set, java.util.Map map) {
    }
}
