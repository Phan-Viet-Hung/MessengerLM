package X;

import android.content.Context;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NEw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6424NEw implements Hmw {
    public InterfaceC6721NSp AsB(Context context, InterfaceC6707NSb interfaceC6707NSb, InterfaceC6732NTa interfaceC6732NTa, C4789Mbg c4789Mbg) {
        csz.A0o(interfaceC6707NSb);
        csz.A0f(interfaceC6732NTa);
        if (!(interfaceC6732NTa instanceof C6177N5h)) {
            return null;
        }
        iei ieiVar = new iei();
        ieiVar.A00 = (C6177N5h) interfaceC6732NTa;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ieiVar;
    }
}
