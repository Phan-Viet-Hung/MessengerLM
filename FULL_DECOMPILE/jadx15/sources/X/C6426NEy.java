package X;

import android.content.Context;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NEy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6426NEy implements Hmw {
    public InterfaceC6721NSp AsB(Context context, InterfaceC6707NSb interfaceC6707NSb, InterfaceC6732NTa interfaceC6732NTa, C4789Mbg c4789Mbg) {
        csz.A0f(interfaceC6732NTa);
        if (!(interfaceC6732NTa instanceof N63)) {
            return null;
        }
        C6408NEg c6408NEg = new C6408NEg();
        c6408NEg.A00 = (N63) interfaceC6732NTa;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c6408NEg;
    }
}
