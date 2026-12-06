package X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: X.LPr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2046LPr extends ct6 implements InterfaceC6871NYo {
    @Override // X.InterfaceC6871NYo
    public ImmutableList Cu4() {
        ImmutableList immutableListA0T = AbstractC1604L6x.A0T(this);
        ArrayList arrayListA02 = 39B.A02(immutableListA0T);
        Iterator it = immutableListA0T.iterator();
        while (it.hasNext()) {
            arrayListA02.add(new C2045LPq(4HW.A0J(it)));
        }
        return ImmutableList.copyOf(arrayListA02);
    }

    @Override // X.InterfaceC6871NYo
    public boolean DBa() {
        return HqC.A1Z(this);
    }
}
