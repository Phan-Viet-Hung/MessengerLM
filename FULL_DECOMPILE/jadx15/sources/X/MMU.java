package X;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MMU {
    public long A00;
    public List A01;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public final int A00(long j) throws 0S4 {
        List list = this.A01;
        int i = 0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((QlD) it.next()).A04 >= this.A00 - j && (i = i + 1) < 0) {
                    3Bc.A0K();
                    throw 0S4.createAndThrow();
                }
            }
        }
        return i;
    }

    public final List A01() {
        List listA1Q = QJb.A1Q(this.A01);
        ArrayList arrayListA0z = 001.A0z();
        Iterator it = listA1Q.iterator();
        while (it.hasNext()) {
            02y r1 = 18k.A1B(it);
            QlD qlD = (QlD) r1.first;
            QlD qlD2 = (QlD) r1.second;
            long j = qlD.A03;
            if (j > 0) {
                long j2 = qlD2.A04;
                if (j2 >= j) {
                    arrayListA0z.add(Long.valueOf(j2 - j));
                }
            }
        }
        return arrayListA0z;
    }
}
