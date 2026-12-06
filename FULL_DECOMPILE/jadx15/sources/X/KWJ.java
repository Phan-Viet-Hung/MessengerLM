package X;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KWJ implements InterfaceC0710KoN {
    public InterfaceC0710KoN A00;
    public InterfaceC0710KoN A01;
    public InterfaceC0710KoN A02;

    @Override // X.InterfaceC0710KoN
    public /* bridge */ /* synthetic */ Object A6e(Object obj, Object obj2) {
        List list = (List) this.A02.A6e(obj, obj2);
        if (list.isEmpty()) {
            return QJa.A00;
        }
        Object objA6e = this.A01.A6e(obj, obj2);
        Object objA6e2 = this.A00.A6e(obj, obj2);
        List listA0E = 3Bc.A0E(objA6e);
        if (objA6e2 == null) {
            return QJb.A1D(list, listA0E);
        }
        return QJb.A1D(Collections.singletonList(objA6e2), QJb.A1D(list, listA0E));
    }
}
