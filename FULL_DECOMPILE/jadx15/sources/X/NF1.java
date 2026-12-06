package X;

import android.content.Context;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NF1 implements Hmw {
    public InterfaceC6721NSp AsB(Context context, InterfaceC6707NSb interfaceC6707NSb, InterfaceC6732NTa interfaceC6732NTa, C4789Mbg c4789Mbg) {
        csz.A0f(interfaceC6732NTa);
        if (!(interfaceC6732NTa instanceof N65)) {
            return null;
        }
        C6410NEi c6410NEi = new C6410NEi();
        c6410NEi.A00 = (N65) interfaceC6732NTa;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c6410NEi;
    }
}
