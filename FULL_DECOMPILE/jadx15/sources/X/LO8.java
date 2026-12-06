package X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LO8 extends ct6 implements YnB {
    public ImmutableList CT9() {
        ImmutableList immutableListCt7 = ((ct6) this).A00.Ct7(-1513641622);
        ArrayList arrayListA02 = 39B.A02(immutableListCt7);
        Iterator it = immutableListCt7.iterator();
        while (it.hasNext()) {
            arrayListA02.add(new LO7(4HW.A0J(it)));
        }
        return ImmutableList.copyOf(arrayListA02);
    }

    public int CTA() {
        return ((ct6) this).A00.BHx(-1310734675);
    }

    public String D4g() {
        return ((ct6) this).A00.CU7(1605650384);
    }

    public boolean Do5() {
        return ((ct6) this).A00.hasFieldValue(-1310734675);
    }
}
