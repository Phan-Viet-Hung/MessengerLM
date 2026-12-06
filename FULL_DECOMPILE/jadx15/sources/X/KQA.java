package X;

import com.facebook.user.model.UserKey;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KQA implements InterfaceC0692Ko5 {
    public final /* synthetic */ InterfaceC0672Knl A00;
    public final /* synthetic */ C1632L7z A01;
    public final /* synthetic */ InterfaceC0692Ko5 A02;
    public final /* synthetic */ UserKey A03;
    public final /* synthetic */ boolean A04;

    public KQA(InterfaceC0672Knl interfaceC0672Knl, C1632L7z c1632L7z, InterfaceC0692Ko5 interfaceC0692Ko5, UserKey userKey, boolean z) {
        this.A01 = c1632L7z;
        this.A03 = userKey;
        this.A00 = interfaceC0672Knl;
        this.A04 = z;
        this.A02 = interfaceC0692Ko5;
    }

    @Override // X.InterfaceC0692Ko5
    public final void ETK() {
        InterfaceC0692Ko5 interfaceC0692Ko5;
        C1632L7z c1632L7z = this.A01;
        UserKey userKey = this.A03;
        IqC iqCA00 = c1632L7z.A00(userKey.id);
        if ((iqCA00 != null && iqCA00.A02 && this.A00.F7s(userKey, this.A04)) || (interfaceC0692Ko5 = this.A02) == null) {
            return;
        }
        interfaceC0692Ko5.ETK();
    }
}
