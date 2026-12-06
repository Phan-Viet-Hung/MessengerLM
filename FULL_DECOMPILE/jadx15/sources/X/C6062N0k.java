package X;

import com.meta.foa.linklauncher.FoaLinkLauncher;

/* JADX INFO: renamed from: X.N0k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6062N0k implements InterfaceC6708NSc {
    public final /* synthetic */ 2Gk A00;
    public final /* synthetic */ C3036Lma A01;

    public C6062N0k(2Gk r1, C3036Lma c3036Lma) {
        this.A01 = c3036Lma;
        this.A00 = r1;
    }

    @Override // X.InterfaceC6708NSc
    public void Elg(String str) {
        csz.A0n(str);
        C3036Lma c3036Lma = this.A01;
        C6404NEc c6404NEc = c3036Lma.A00;
        if (c6404NEc != null) {
            P9c p9c = c6404NEc.A00;
            AZ7 az7 = c6404NEc.A01.A01;
            p9c.A00(((4w8) az7).A08, ((4w8) az7).A05.A0B, str);
        }
        FoaLinkLauncher.A00.A00(this.A00.A0D.A0B, c3036Lma.A01, 0Rv.A0Y, 0Rv.A01, str);
    }
}
