package X;

import com.facebook.auth.usersession.FbUserSession;

/* JADX INFO: renamed from: X.Msv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5625Msv implements NS8 {
    public final /* synthetic */ C5230Mk9 A00;
    public final /* synthetic */ MLJ A01;
    public final /* synthetic */ FbUserSession A02;

    public C5625Msv(C5230Mk9 c5230Mk9, MLJ mlj, FbUserSession fbUserSession) {
        this.A00 = c5230Mk9;
        this.A01 = mlj;
        this.A02 = fbUserSession;
    }

    @Override // X.NS8
    public void EZk() {
        C5230Mk9 c5230Mk9 = this.A00;
        MLJ mlj = c5230Mk9.A00;
        if (mlj == null || !this.A01.equals(mlj)) {
            return;
        }
        c5230Mk9.A01 = null;
        c5230Mk9.A00 = null;
        c5230Mk9.A02 = false;
        C5230Mk9.A00(c5230Mk9, this.A02);
    }
}
