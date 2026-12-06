package X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: X.LNm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1989LNm extends ct6 implements InterfaceC6758NUf {
    @Override // X.InterfaceC6758NUf
    public ImmutableList DEQ() {
        ImmutableList immutableListCt7 = ((ct6) this).A00.Ct7(-413102376);
        ArrayList arrayListA02 = 39B.A02(immutableListCt7);
        Iterator it = immutableListCt7.iterator();
        while (it.hasNext()) {
            arrayListA02.add(new C1988LNl(4HW.A0J(it)));
        }
        return ImmutableList.copyOf(arrayListA02);
    }
}
