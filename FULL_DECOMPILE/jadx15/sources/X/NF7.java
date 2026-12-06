package X;

import android.content.Context;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NF7 implements Hmw {
    public InterfaceC6721NSp AsB(Context context, InterfaceC6707NSb interfaceC6707NSb, InterfaceC6732NTa interfaceC6732NTa, C4789Mbg c4789Mbg) {
        csz.A0f(interfaceC6732NTa);
        if (!(interfaceC6732NTa instanceof N6E)) {
            return null;
        }
        C6413NEl c6413NEl = new C6413NEl();
        c6413NEl.A00 = (N6E) interfaceC6732NTa;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c6413NEl;
    }
}
