package X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: X.LQh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2062LQh extends ct6 implements NWV {
    @Override // X.NWV
    public ImmutableList BZF() {
        ImmutableList immutableListA0e = ANS.A0e(this);
        ArrayList arrayListA02 = 39B.A02(immutableListA0e);
        Iterator it = immutableListA0e.iterator();
        while (it.hasNext()) {
            arrayListA02.add(new C2061LQg(4HW.A0J(it)));
        }
        return ImmutableList.copyOf(arrayListA02);
    }
}
