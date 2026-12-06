package X;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NFD implements Hmw {
    public InterfaceC6721NSp AsB(Context context, InterfaceC6707NSb interfaceC6707NSb, InterfaceC6732NTa interfaceC6732NTa, C4789Mbg c4789Mbg) {
        18m.A1A(context, interfaceC6707NSb, interfaceC6732NTa);
        if (!(interfaceC6732NTa instanceof C6185N5p)) {
            return null;
        }
        C6185N5p c6185N5p = (C6185N5p) interfaceC6732NTa;
        List list = c6185N5p.A00;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (it.next() instanceof C6173N5d) {
                    csz.A0n(context);
                    csz.A0f(list);
                    List listA00 = C5206Mji.A00(context, interfaceC6707NSb, list);
                    ArrayList arrayListA02 = 39B.A02(listA00);
                    Iterator it2 = listA00.iterator();
                    while (it2.hasNext()) {
                        arrayListA02.add(((C4379MNg) it2.next()).A01);
                    }
                    if (!arrayListA02.isEmpty()) {
                        c6185N5p = new C6185N5p(arrayListA02);
                        break;
                    }
                    return null;
                }
            }
        }
        if5 if5Var = new if5();
        if5Var.A00 = c6185N5p;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return if5Var;
    }
}
