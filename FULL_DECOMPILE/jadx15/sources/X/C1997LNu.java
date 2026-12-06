package X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: X.LNu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1997LNu extends ct6 implements InterfaceC6768NUp {
    @Override // X.InterfaceC6768NUp
    public ImmutableList Cuq() {
        ImmutableList immutableListCt7 = ((ct6) this).A00.Ct7(1097546742);
        ArrayList arrayListA02 = 39B.A02(immutableListCt7);
        Iterator it = immutableListCt7.iterator();
        while (it.hasNext()) {
            arrayListA02.add(new C1996LNt(4HW.A0J(it)));
        }
        return ImmutableList.copyOf(arrayListA02);
    }
}
