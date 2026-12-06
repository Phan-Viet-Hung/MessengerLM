package X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LQ5 extends ct6 implements InterfaceC6893NZk {
    @Override // X.InterfaceC6893NZk
    public ImmutableList Cu4() {
        ImmutableList immutableListA0T = AbstractC1604L6x.A0T(this);
        ArrayList arrayListA02 = 39B.A02(immutableListA0T);
        Iterator it = immutableListA0T.iterator();
        while (it.hasNext()) {
            arrayListA02.add(new LQ3(4HW.A0J(it)));
        }
        return ImmutableList.copyOf(arrayListA02);
    }

    @Override // X.InterfaceC6893NZk
    public String DLA() {
        return ((ct6) this).A00.CU7(1270488759);
    }

    @Override // X.InterfaceC6893NZk
    public /* bridge */ /* synthetic */ NW5 DQJ() {
        5xB r1 = ((ct6) this).A00.CU8(210515093);
        if (r1 != null) {
            return new LQ4(r1);
        }
        return null;
    }
}
