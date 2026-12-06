package X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.LinkedHashSet;

/* JADX INFO: renamed from: X.KNx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC0018KNx implements Q6w {
    public ImmutableList EJU(ImmutableList immutableList) {
        csz.A0n(immutableList);
        if (immutableList.isEmpty()) {
            return immutableList;
        }
        LinkedHashSet linkedHashSetA18 = 4HW.A18();
        ArrayList arrayListA02 = 39B.A02(immutableList);
        for (Object obj : immutableList) {
            csz.A0p(obj);
            PEs pEs = (PEs) obj;
            ImmutableList immutableList2 = pEs.A01;
            ArrayList arrayListA0z = 001.A0z();
            for (Object obj2 : immutableList2) {
                csz.A0p(obj2);
                String strA03 = Ndt.A00((Ndq) obj2).A03();
                if (strA03 == null) {
                    strA03 = 18l.A0f();
                }
                7Bt.A1R(strA03, obj2, linkedHashSetA18, arrayListA0z);
            }
            arrayListA02.add(HqE.A0T(pEs, ImmutableList.copyOf(arrayListA0z)));
        }
        return ImmutableList.copyOf(arrayListA02);
    }

    public String toString() {
        return "FirstSectionDedupMutateFunction";
    }
}
