package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MSK {
    public static final C2411LbY A00(8M6 r6, List list) {
        Object next;
        ArrayList arrayListA0z;
        csz.A0q(r6, 1);
        if (!001.A1W(18k.A0n(r6.A00), 0ry.A09)) {
            ((19p) 195.A02(81927)).A0H();
            boolean zA1Y = 18k.A1Y(1B2.A06(), 72342715441950731L);
            if (list != null && !list.isEmpty()) {
                Iterator it = list.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!((fth) next).E4l());
                fth fthVar = (fth) next;
                if (fthVar != null && zA1Y) {
                    ((19p) 195.A02(81927)).A0H();
                    if (18k.A1Y(1B2.A06(), 72342715442081804L)) {
                        arrayListA0z = 001.A0z();
                        for (Object obj : list) {
                            if (!((fth) obj).E4l()) {
                                arrayListA0z.add(obj);
                            }
                        }
                    } else {
                        arrayListA0z = QJa.A00;
                    }
                    C2411LbY c2411LbY = new C2411LbY();
                    c2411LbY.A00 = fthVar;
                    c2411LbY.A01 = arrayListA0z;
                    c2411LbY.A02 = true;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c2411LbY;
                }
            }
        }
        return null;
    }
}
