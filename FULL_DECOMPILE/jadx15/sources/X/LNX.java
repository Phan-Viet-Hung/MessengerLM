package X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LNX extends ct6 implements NZV {
    @Override // X.NZV
    public /* bridge */ /* synthetic */ NUV BdH() {
        5xB r1 = ((ct6) this).A00.CU8(96784904);
        if (r1 != null) {
            return new LNV(r1);
        }
        return null;
    }

    @Override // X.NZV
    public boolean DBa() {
        return HqC.A1Z(this);
    }

    @Override // X.NZV
    public ImmutableList DBn() {
        ImmutableList immutableListCt7 = ((ct6) this).A00.Ct7(661869171);
        ArrayList arrayListA02 = 39B.A02(immutableListCt7);
        Iterator it = immutableListCt7.iterator();
        while (it.hasNext()) {
            arrayListA02.add(new LNW(4HW.A0J(it)));
        }
        return ImmutableList.copyOf(arrayListA02);
    }
}
