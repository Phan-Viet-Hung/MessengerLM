package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LH5 extends AbstractC3495Ltz {
    public 5nA A00;
    public List A01;

    /* JADX WARN: Type inference failed for: r3v0, types: [boolean] */
    @Override // X.AbstractC3495Ltz
    public 1Jx render(2Gk r6, MM5 mm5) {
        ?? A1Q = 18m.A1Q(r6, mm5);
        List list = this.A01;
        if (list == null || list.isEmpty() || list.size() < A1Q) {
            return null;
        }
        ArrayList arrayListA0z = 001.A0z();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            it.next();
        }
        LI3 li3 = new LI3();
        li3.A01 = arrayListA0z;
        li3.A00 = 0;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        EnumC4058MAd enumC4058MAd = EnumC4058MAd.ON_SURFACE;
        C3622Lw3 c3622Lw3 = new C3622Lw3();
        c3622Lw3.A00 = li3;
        c3622Lw3.A01 = enumC4058MAd;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3622Lw3;
    }
}
