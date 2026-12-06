package X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LR4 extends ct6 implements InterfaceC6823NWs {
    @Override // X.InterfaceC6823NWs
    public ImmutableList DO3() {
        ImmutableList immutableListCt7 = ((ct6) this).A00.Ct7(111433583);
        ArrayList arrayListA02 = 39B.A02(immutableListCt7);
        Iterator it = immutableListCt7.iterator();
        while (it.hasNext()) {
            arrayListA02.add(new IN6(4HW.A0J(it)));
        }
        return ImmutableList.copyOf(arrayListA02);
    }
}
