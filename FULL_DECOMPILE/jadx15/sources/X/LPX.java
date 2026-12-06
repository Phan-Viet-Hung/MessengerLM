package X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LPX extends ct6 implements InterfaceC6866NYj {
    @Override // X.InterfaceC6866NYj
    public ImmutableList BZF() {
        ImmutableList immutableListA0e = ANS.A0e(this);
        ArrayList arrayListA02 = 39B.A02(immutableListA0e);
        Iterator it = immutableListA0e.iterator();
        while (it.hasNext()) {
            arrayListA02.add(new LPW(4HW.A0J(it)));
        }
        return ImmutableList.copyOf(arrayListA02);
    }

    @Override // X.InterfaceC6866NYj
    public /* bridge */ /* synthetic */ InterfaceC6793NVo CXx() {
        5xB r1 = ((ct6) this).A00.CU8(883555422);
        if (r1 != null) {
            return new ZTf(r1);
        }
        return null;
    }
}
