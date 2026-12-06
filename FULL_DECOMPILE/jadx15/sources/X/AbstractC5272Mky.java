package X;

import android.view.animation.PathInterpolator;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: renamed from: X.Mky, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5272Mky {
    public static final PathInterpolator A00 = new PathInterpolator(0.4f, 0.0f, 0.2f, 1.0f);
    public static final fu1 A01 = AbstractC1602L6v.A0f(1MO.A00(300));

    public static final MQA A00(C4414MOp c4414MOp, Integer num) {
        boolean zA1Q = 18m.A1Q(c4414MOp, num);
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return c4414MOp.A03;
        }
        if (iIntValue == zA1Q) {
            return c4414MOp.A02;
        }
        throw 18k.A1A();
    }

    public static final MPK A01(List list, List list2) {
        csz.A0n(list);
        csz.A0o(list2);
        Object obj = null;
        if (list2.isEmpty()) {
            return null;
        }
        ListIterator listIteratorA0x = 18l.A0x(list);
        loop0: while (listIteratorA0x.hasPrevious()) {
            Object objPrevious = listIteratorA0x.previous();
            MPK mpk = (MPK) objPrevious;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (csz.areEqual(((MPK) it.next()).A01, mpk.A01)) {
                        }
                    }
                }
            }
            obj = objPrevious;
        }
        return (MPK) obj;
    }

    public static final List A02(List list, List list2) {
        Object objPrevious;
        if (list2.isEmpty()) {
            return QJa.A00;
        }
        LinkedHashSet linkedHashSetA18 = 4HW.A18();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            linkedHashSetA18.add(((MO9) it.next()).A01.A01);
        }
        ListIterator listIteratorA0x = 18l.A0x(list);
        while (listIteratorA0x.hasPrevious()) {
            objPrevious = listIteratorA0x.previous();
            if (!linkedHashSetA18.contains(((MO9) objPrevious).A01.A01)) {
                return QJb.A1X(QJb.A1D(list2, 3Bc.A0E(objPrevious)), 3);
            }
        }
        objPrevious = null;
        return QJb.A1X(QJb.A1D(list2, 3Bc.A0E(objPrevious)), 3);
    }
}
