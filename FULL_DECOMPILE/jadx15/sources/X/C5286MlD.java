package X;

import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: X.MlD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5286MlD {
    public static final List A04 = Arrays.asList("java.", "javax.", "android.");
    public final 0MK A01 = AbstractC1601L6u.A0O();
    public final 0MK A00 = 18v.A00(147715);
    public final ConcurrentHashMap A02 = 7Br.A1A();
    public final AtomicInteger A03 = new AtomicInteger();

    public static final QuickPerformanceLogger A00(C5286MlD c5286MlD) {
        return AbstractC1602L6v.A0n(c5286MlD.A01);
    }

    public static final void A01(C5286MlD c5286MlD, Throwable th, int i) {
        Object next;
        Iterator it = 1qe.A0K(1ft.A02(th, L82.A01(29)), 5).iterator();
        loop0: while (true) {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
            List list = A04;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    String strA0n = 001.A0n(it2);
                    String strA0e = 001.A0e(next);
                    csz.A0o(strA0n);
                    if (strA0e.startsWith(strA0n)) {
                        break loop0;
                    }
                }
            }
        }
        AbstractC1602L6v.A0n(c5286MlD.A01).markerAnnotate(971386079, i, "last_error_type", next != null ? 001.A0d(next) : "other");
    }

    public final void A02(9ef r6, Throwable th) {
        csz.A0n(r6);
        String str = r6.A07;
        int i = r6.A00;
        Number number = (Number) this.A02.remove(str);
        if (number != null) {
            int iIntValue = number.intValue();
            A01(this, th, iIntValue);
            AbstractC1602L6v.A0n(this.A01).markerAnnotate(971386079, iIntValue, "retry_count", i);
            AbstractC1602L6v.A0n(this.A01).markerEnd(971386079, iIntValue, (short) 3);
        }
    }
}
