package X;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KWG implements InterfaceC0710KoN {
    public Iterable A00;

    @Override // X.InterfaceC0710KoN
    public /* bridge */ /* synthetic */ Object A6e(Object obj, Object obj2) {
        Iterable iterable = this.A00;
        ArrayList arrayListA0z = 001.A0z();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            QJc.A1p((Iterable) ((InterfaceC0710KoN) it.next()).A6e(obj, obj2), arrayListA0z);
        }
        return arrayListA0z;
    }
}
