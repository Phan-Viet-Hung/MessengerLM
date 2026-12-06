package X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: X.LRe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2085LRe extends ct6 implements NZ9 {
    @Override // X.NZ9
    public 3Wn DEO() {
        return ((ct6) this).A00.CU4(180726021, 3Wn.A02);
    }

    @Override // X.NZ9
    public ImmutableList DEQ() {
        ImmutableList immutableListCt7 = ((ct6) this).A00.Ct7(-413102376);
        ArrayList arrayListA02 = 39B.A02(immutableListCt7);
        Iterator it = immutableListCt7.iterator();
        while (it.hasNext()) {
            arrayListA02.add(new C2084LRd(4HW.A0J(it)));
        }
        return ImmutableList.copyOf(arrayListA02);
    }
}
