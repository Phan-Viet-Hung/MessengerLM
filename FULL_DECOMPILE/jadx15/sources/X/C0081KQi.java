package X;

import com.facebook.auth.usersession.FbUserSession;

/* JADX INFO: renamed from: X.KQi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0081KQi implements InterfaceC0698KoB {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ JuJ A01;

    public C0081KQi(FbUserSession fbUserSession, JuJ juJ) {
        this.A01 = juJ;
        this.A00 = fbUserSession;
    }

    @Override // X.InterfaceC0698KoB
    public void onCancel() {
        this.A01.A01(this.A00);
    }
}
