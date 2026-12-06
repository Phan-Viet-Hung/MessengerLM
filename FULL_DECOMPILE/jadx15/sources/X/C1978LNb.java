package X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: X.LNb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1978LNb extends ct6 implements NYT {
    @Override // X.NYT
    public /* bridge */ /* synthetic */ InterfaceC6919NaA D1O() {
        5xB r1 = ((ct6) this).A00.CU8(1985941072);
        if (r1 != null) {
            return new LNZ(r1);
        }
        return null;
    }

    @Override // X.NYT
    public ImmutableList DXf() {
        ImmutableList immutableListCt7 = ((ct6) this).A00.Ct7(-1850360687);
        ArrayList arrayListA02 = 39B.A02(immutableListCt7);
        Iterator it = immutableListCt7.iterator();
        while (it.hasNext()) {
            arrayListA02.add(new C1977LNa(4HW.A0J(it)));
        }
        return ImmutableList.copyOf(arrayListA02);
    }
}
