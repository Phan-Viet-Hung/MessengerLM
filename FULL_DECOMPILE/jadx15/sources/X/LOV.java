package X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LOV extends ct6 implements NZZ {
    @Override // X.NZZ
    public String Cft() {
        return ((ct6) this).A00.CU7(-1840838931);
    }

    @Override // X.NZZ
    public ImmutableList DFo() {
        ImmutableList immutableListCt7 = ((ct6) this).A00.Ct7(-135475059);
        ArrayList arrayListA02 = 39B.A02(immutableListCt7);
        Iterator it = immutableListCt7.iterator();
        while (it.hasNext()) {
            arrayListA02.add(new LOU(4HW.A0J(it)));
        }
        return ImmutableList.copyOf(arrayListA02);
    }

    @Override // X.NZZ
    public String getId() {
        return 7Bs.A0r(this);
    }
}
