package X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LQC extends ct6 implements InterfaceC6877NYu {
    @Override // X.InterfaceC6877NYu
    public String Cqc() {
        return ((ct6) this).A00.CU7(-934795532);
    }

    @Override // X.InterfaceC6877NYu
    public ImmutableList DC9() {
        ImmutableList immutableListCt7 = ((ct6) this).A00.Ct7(-1525319953);
        ArrayList arrayListA02 = 39B.A02(immutableListCt7);
        Iterator it = immutableListCt7.iterator();
        while (it.hasNext()) {
            arrayListA02.add(new LQB(4HW.A0J(it)));
        }
        return ImmutableList.copyOf(arrayListA02);
    }
}
