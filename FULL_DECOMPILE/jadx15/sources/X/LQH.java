package X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LQH extends ct6 implements NWG {
    @Override // X.NWG
    public ImmutableList BZF() {
        ImmutableList immutableListA0e = ANS.A0e(this);
        ArrayList arrayListA02 = 39B.A02(immutableListA0e);
        Iterator it = immutableListA0e.iterator();
        while (it.hasNext()) {
            arrayListA02.add(new LQG(4HW.A0J(it)));
        }
        return ImmutableList.copyOf(arrayListA02);
    }
}
