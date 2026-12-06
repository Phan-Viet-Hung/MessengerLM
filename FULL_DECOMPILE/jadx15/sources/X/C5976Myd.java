package X;

import com.facebook.auth.usersession.FbUserSession;

/* JADX INFO: renamed from: X.Myd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5976Myd implements InterfaceC0707KoK {
    public final /* synthetic */ 2Vu A00;
    public final /* synthetic */ C3636LwI A01;
    public final /* synthetic */ Xc7 A02;
    public final /* synthetic */ XWI A03;
    public final /* synthetic */ boolean A04;

    public C5976Myd(2Vu r1, C3636LwI c3636LwI, Xc7 xc7, XWI xwi, boolean z) {
        this.A00 = r1;
        this.A04 = z;
        this.A03 = xwi;
        this.A01 = c3636LwI;
        this.A02 = xc7;
    }

    @Override // X.InterfaceC0707KoK
    public void F9U(NVQ nvq) {
        this.A00.A02(nvq);
        if (this.A04) {
            return;
        }
        FbUserSession fbUserSession = this.A01.A00;
        String str = this.A02.A04;
        csz.A0a(str);
        XWI.A01(fbUserSession, false, str, nvq.AFG().DKn());
    }
}
