package X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: X.LQm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2067LQm extends ct6 implements NZ2 {
    @Override // X.NZ2
    public /* bridge */ /* synthetic */ NZ1 CoE() {
        5xB r1 = ((ct6) this).A00.CU8(-1915999375);
        if (r1 != null) {
            return new C2065LQk(r1);
        }
        return null;
    }

    @Override // X.NZ2
    public ImmutableList Cyr() {
        ImmutableList immutableListCt7 = ((ct6) this).A00.Ct7(947936814);
        ArrayList arrayListA02 = 39B.A02(immutableListCt7);
        Iterator it = immutableListCt7.iterator();
        while (it.hasNext()) {
            arrayListA02.add(new C2066LQl(4HW.A0J(it)));
        }
        return ImmutableList.copyOf(arrayListA02);
    }
}
