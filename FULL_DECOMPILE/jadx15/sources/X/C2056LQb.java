package X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: X.LQb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2056LQb extends ct6 implements InterfaceC6927NaI {
    @Override // X.InterfaceC6927NaI
    public /* bridge */ /* synthetic */ NWQ CnT() {
        5xB r1 = ((ct6) this).A00.CU8(107953784);
        if (r1 != null) {
            return new LQY(r1);
        }
        return null;
    }

    @Override // X.InterfaceC6927NaI
    public ImmutableList Cu4() {
        ImmutableList immutableListA0T = AbstractC1604L6x.A0T(this);
        ArrayList arrayListA02 = 39B.A02(immutableListA0T);
        Iterator it = immutableListA0T.iterator();
        while (it.hasNext()) {
            arrayListA02.add(new LQZ(4HW.A0J(it)));
        }
        return ImmutableList.copyOf(arrayListA02);
    }

    @Override // X.InterfaceC6927NaI
    public String DLA() {
        return ((ct6) this).A00.CU7(1270488759);
    }

    @Override // X.InterfaceC6927NaI
    public /* bridge */ /* synthetic */ NWR DQN() {
        5xB r1 = ((ct6) this).A00.CU8(210515093);
        if (r1 != null) {
            return new C2055LQa(r1);
        }
        return null;
    }
}
