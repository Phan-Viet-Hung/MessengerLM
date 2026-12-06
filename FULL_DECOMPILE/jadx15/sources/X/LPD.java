package X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LPD extends ct6 implements Dgi {
    public /* bridge */ /* synthetic */ DgM BBf() {
        5xB r1 = ((ct6) this).A00.CU8(1403966503);
        if (r1 != null) {
            return new LPB(r1);
        }
        return null;
    }

    public /* bridge */ /* synthetic */ DfV BwI() {
        5xB r1 = HqC.A0L(this);
        if (r1 != null) {
            return new LPC(r1);
        }
        return null;
    }

    public ImmutableList Bxp() {
        ImmutableList immutableListCt7 = ((ct6) this).A00.Ct7(1231590090);
        ArrayList arrayListA02 = 39B.A02(immutableListCt7);
        Iterator it = immutableListCt7.iterator();
        while (it.hasNext()) {
            arrayListA02.add(new ZSa(4HW.A0J(it)));
        }
        return ImmutableList.copyOf(arrayListA02);
    }
}
