package X;

import android.view.ViewPropertyAnimator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: X.MXw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4648MXw {
    public final long A00;
    public final List A01;

    public C4648MXw(List list) {
        long jLongValue;
        csz.A0n(list);
        this.A01 = list;
        Iterator it = list.iterator();
        if (it.hasNext()) {
            ViewPropertyAnimator viewPropertyAnimator = (ViewPropertyAnimator) it.next();
            Long lValueOf = Long.valueOf(viewPropertyAnimator.getDuration() + viewPropertyAnimator.getStartDelay());
            while (it.hasNext()) {
                ViewPropertyAnimator viewPropertyAnimator2 = (ViewPropertyAnimator) it.next();
                Long lValueOf2 = Long.valueOf(viewPropertyAnimator2.getDuration() + viewPropertyAnimator2.getStartDelay());
                if (lValueOf.compareTo(lValueOf2) < 0) {
                    lValueOf = lValueOf2;
                }
            }
            jLongValue = lValueOf.longValue();
        } else {
            jLongValue = 500;
        }
        this.A00 = jLongValue;
    }
}
