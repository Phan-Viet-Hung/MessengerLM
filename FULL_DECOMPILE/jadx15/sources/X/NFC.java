package X;

import android.content.Context;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NFC implements Hmw {
    public InterfaceC6721NSp AsB(Context context, InterfaceC6707NSb interfaceC6707NSb, InterfaceC6732NTa interfaceC6732NTa, C4789Mbg c4789Mbg) {
        csz.A0f(interfaceC6732NTa);
        if (!(interfaceC6732NTa instanceof N6F)) {
            return null;
        }
        C6415NEn c6415NEn = new C6415NEn();
        c6415NEn.A00 = (N6F) interfaceC6732NTa;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c6415NEn;
    }
}
