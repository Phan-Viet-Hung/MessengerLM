package X;

import com.facebook.user.model.User;

/* JADX INFO: renamed from: X.KQf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0078KQf implements Hn5 {
    public final /* synthetic */ NsZ A00;
    public final /* synthetic */ User A01;

    public C0078KQf(NsZ nsZ, User user) {
        this.A00 = nsZ;
        this.A01 = user;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public final void EZj(boolean z) throws 0S4 {
        if (z) {
            NsZ nsZ = this.A00;
            Opg opg = nsZ.A02;
            if (opg == null) {
                Fv3.A19();
                throw 0S4.createAndThrow();
            }
            opg.A00(this.A01);
            nsZ.A1j();
        }
    }

    public /* synthetic */ void F23() {
    }
}
