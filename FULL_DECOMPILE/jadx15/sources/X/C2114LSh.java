package X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: X.LSh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2114LSh extends ct6 implements InterfaceC6851NXu {
    @Override // X.InterfaceC6851NXu
    public ImmutableList DEQ() {
        ImmutableList immutableListCt7 = ((ct6) this).A00.Ct7(-413102376);
        ArrayList arrayListA02 = 39B.A02(immutableListCt7);
        Iterator it = immutableListCt7.iterator();
        while (it.hasNext()) {
            arrayListA02.add(new C2113LSg(4HW.A0J(it)));
        }
        return ImmutableList.copyOf(arrayListA02);
    }
}
