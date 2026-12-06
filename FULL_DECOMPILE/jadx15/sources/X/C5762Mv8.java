package X;

import com.facebook.auth.usersession.FbUserSession;

/* JADX INFO: renamed from: X.Mv8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5762Mv8 implements Yar {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ InterfaceC6744NTn A01;

    public C5762Mv8(FbUserSession fbUserSession, InterfaceC6744NTn interfaceC6744NTn) {
        this.A01 = interfaceC6744NTn;
        this.A00 = fbUserSession;
    }

    public final void EbN(Tag tag) {
        csz.A0n(tag);
        InterfaceC6744NTn interfaceC6744NTn = this.A01;
        String str = tag.A02;
        if (interfaceC6744NTn.EbK(str)) {
            ((Xgc) 195.A02(196726)).A0F(this.A00, str);
        }
    }
}
