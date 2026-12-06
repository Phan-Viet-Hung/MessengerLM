package X;

import android.content.Context;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NFV implements Hmw {
    public InterfaceC6721NSp AsB(Context context, InterfaceC6707NSb interfaceC6707NSb, InterfaceC6732NTa interfaceC6732NTa, C4789Mbg c4789Mbg) {
        csz.A0f(interfaceC6732NTa);
        if (!(interfaceC6732NTa instanceof C6175N5f)) {
            return null;
        }
        C6175N5f c6175N5f = (C6175N5f) interfaceC6732NTa;
        N6B n6b = c6175N5f.A01;
        Integer numValueOf = Integer.valueOf(c6175N5f.A00);
        csz.A0n(n6b);
        C6419NEr c6419NEr = new C6419NEr();
        c6419NEr.A00 = n6b;
        c6419NEr.A01 = numValueOf;
        c6419NEr.A02 = true;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c6419NEr;
    }
}
