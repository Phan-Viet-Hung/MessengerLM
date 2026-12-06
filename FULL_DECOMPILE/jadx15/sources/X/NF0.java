package X;

import android.content.Context;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NF0 implements Hmw {
    public InterfaceC6721NSp AsB(Context context, InterfaceC6707NSb interfaceC6707NSb, InterfaceC6732NTa interfaceC6732NTa, C4789Mbg c4789Mbg) {
        csz.A0f(interfaceC6732NTa);
        if (!(interfaceC6732NTa instanceof N6J)) {
            return null;
        }
        C6409NEh c6409NEh = new C6409NEh();
        c6409NEh.A00 = (N6J) interfaceC6732NTa;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c6409NEh;
    }
}
