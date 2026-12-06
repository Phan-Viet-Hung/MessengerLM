package X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: X.LQf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2060LQf extends ct6 implements NZ0 {
    @Override // X.NZ0
    public /* bridge */ /* synthetic */ NWT CnU() {
        5xB r1 = ((ct6) this).A00.CU8(107953784);
        if (r1 != null) {
            return new C2058LQd(r1);
        }
        return null;
    }

    @Override // X.NZ0
    public ImmutableList Cu4() {
        ImmutableList immutableListA0T = AbstractC1604L6x.A0T(this);
        ArrayList arrayListA02 = 39B.A02(immutableListA0T);
        Iterator it = immutableListA0T.iterator();
        while (it.hasNext()) {
            arrayListA02.add(new C2059LQe(4HW.A0J(it)));
        }
        return ImmutableList.copyOf(arrayListA02);
    }
}
