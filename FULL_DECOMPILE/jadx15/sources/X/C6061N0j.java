package X;

import android.net.Uri;
import com.meta.foa.linklauncher.FoaLinkLauncher;

/* JADX INFO: renamed from: X.N0j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6061N0j implements InterfaceC6708NSc {
    public final /* synthetic */ 65P A00;
    public final /* synthetic */ InterfaceC6707NSb A01;

    public C6061N0j(65P r1, InterfaceC6707NSb interfaceC6707NSb) {
        this.A00 = r1;
        this.A01 = interfaceC6707NSb;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0012  */
    @Override // X.InterfaceC6708NSc
    public void Elg(String str) {
        boolean z;
        csz.A0n(str);
        Uri uriA04 = null;
        try {
            uriA04 = 09E.A04(str);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        if (uriA04 != null) {
            z = ES6.A00(uriA04) != null;
        }
        FoaLinkLauncher.A00.A00(Fv3.A05(this.A00), this.A01, 0Rv.A0Y, z ? 0Rv.A01 : 0Rv.A00, str);
    }
}
