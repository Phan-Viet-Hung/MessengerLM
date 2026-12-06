package X;

import android.content.Context;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NFW implements Hmw {
    public InterfaceC6721NSp AsB(Context context, InterfaceC6707NSb interfaceC6707NSb, InterfaceC6732NTa interfaceC6732NTa, C4789Mbg c4789Mbg) {
        csz.A0f(interfaceC6732NTa);
        csz.A0g(c4789Mbg);
        if (!(interfaceC6732NTa instanceof N5T)) {
            return null;
        }
        N5T n5t = (N5T) interfaceC6732NTa;
        Integer num = n5t.A00;
        csz.A0n(num);
        MN4 mn4 = new MN4();
        mn4.A00 = num;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        if9 if9Var = new if9();
        if9Var.A00 = n5t;
        if9Var.A01 = mn4;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return if9Var;
    }
}
