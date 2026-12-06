package X;

import java.util.BitSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LEc extends AbstractC4711MaN {
    public BitSet A00;

    public C5534MrR A02() {
        A01();
        java.util.Map map = this.A02;
        LinkedHashMap linkedHashMapA13 = 18k.A13();
        Iterator itA17 = 001.A17(map);
        while (itA17.hasNext()) {
            java.util.Map.Entry entryA1A = 001.A1A(itA17);
            4HX.A1U(entryA1A.getKey(), linkedHashMapA13, entryA1A, C5534MrR.A03);
        }
        java.util.Map mapA0I = 4NS.A0I(map);
        long j = super.A00;
        Boolean bool = this.A01;
        C5534MrR c5534MrR = new C5534MrR();
        c5534MrR.A01 = mapA0I;
        c5534MrR.A02 = linkedHashMapA13;
        c5534MrR.A00 = new V2k(bool, (Integer) null, 4HV.A00(1216), (String) null, (String) null, mapA0I, linkedHashMapA13, 719983200, j, true);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5534MrR;
    }
}
