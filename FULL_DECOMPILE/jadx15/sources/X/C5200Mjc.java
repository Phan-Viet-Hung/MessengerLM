package X;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: X.Mjc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5200Mjc {
    public static final C5200Mjc A00 = new C5200Mjc();

    public static final int A00(C5307Mm5 c5307Mm5) {
        InterfaceC6732NTa interfaceC6732NTa = c5307Mm5.A00;
        if (interfaceC6732NTa instanceof C6188N5s) {
            return 0;
        }
        if (interfaceC6732NTa instanceof N6H) {
            return 1;
        }
        if (interfaceC6732NTa instanceof C6193N5x) {
            List list = ((C6193N5x) interfaceC6732NTa).A01;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (C5307Mm5.A00(it) instanceof N6H) {
                        return 1;
                    }
                }
            }
        } else if (interfaceC6732NTa instanceof N6E) {
            return 2;
        }
        return Integer.MAX_VALUE;
    }
}
