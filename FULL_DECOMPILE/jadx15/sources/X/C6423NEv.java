package X;

import android.content.Context;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NEv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6423NEv implements Hmw {
    public InterfaceC6721NSp AsB(Context context, InterfaceC6707NSb interfaceC6707NSb, InterfaceC6732NTa interfaceC6732NTa, C4789Mbg c4789Mbg) {
        csz.A0f(interfaceC6732NTa);
        if (!(interfaceC6732NTa instanceof C6186N5q)) {
            return null;
        }
        ieh iehVar = new ieh();
        iehVar.A00 = (C6186N5q) interfaceC6732NTa;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return iehVar;
    }
}
