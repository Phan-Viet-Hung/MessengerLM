package X;

import android.content.Context;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NFS implements Hmw {
    public InterfaceC6721NSp AsB(Context context, InterfaceC6707NSb interfaceC6707NSb, InterfaceC6732NTa interfaceC6732NTa, C4789Mbg c4789Mbg) {
        csz.A0f(interfaceC6732NTa);
        csz.A0g(c4789Mbg);
        if (!(interfaceC6732NTa instanceof N6B)) {
            return null;
        }
        C6419NEr c6419NEr = new C6419NEr();
        c6419NEr.A00 = (N6B) interfaceC6732NTa;
        c6419NEr.A01 = null;
        c6419NEr.A02 = true;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c6419NEr;
    }
}
