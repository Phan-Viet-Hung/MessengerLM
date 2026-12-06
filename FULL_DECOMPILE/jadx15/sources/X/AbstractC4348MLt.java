package X;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: X.MLt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4348MLt {
    public final boolean A00() {
        if (!(this instanceof MAE)) {
            return false;
        }
        List list = ((MAE) this).A04;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (it.next() instanceof C6224N7c) {
                return true;
            }
        }
        return false;
    }
}
