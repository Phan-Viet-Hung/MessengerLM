package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.status.data.model.StatusElementModel;

/* JADX INFO: renamed from: X.LqS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3276LqS extends 1NX {
    public final FbUserSession A00;
    public final MYW A01;
    public final MigColorScheme A02;

    public C3276LqS(FbUserSession fbUserSession, MYW myw, MigColorScheme migColorScheme) {
        this.A00 = fbUserSession;
        this.A02 = migColorScheme;
        this.A01 = myw;
    }

    public 1Jx render(2Gk r22) {
        csz.A0q(r22, 0);
        MYW myw = this.A01;
        StatusElementModel statusElementModel = myw.A01;
        if (statusElementModel == null) {
            return null;
        }
        return new C3638LwK(this.A00, 20V.A0A, null, this.A02, MDN.A04, statusElementModel, null, null, null, 1.0f, 1, false, true, !myw.A02, false, false, false, true, myw.A03);
    }
}
