package X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: X.LPl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2040LPl extends ct6 implements InterfaceC6890NZh {
    @Override // X.InterfaceC6890NZh
    public ImmutableList BAY() {
        ImmutableList immutableListCt7 = ((ct6) this).A00.Ct7(805757278);
        ArrayList arrayListA02 = 39B.A02(immutableListCt7);
        Iterator it = immutableListCt7.iterator();
        while (it.hasNext()) {
            arrayListA02.add(new C2039LPk(4HW.A0J(it)));
        }
        return ImmutableList.copyOf(arrayListA02);
    }

    @Override // X.InterfaceC6890NZh
    public String Bdh() {
        return ((ct6) this).A00.CU7(-1938755376);
    }

    @Override // X.InterfaceC6890NZh
    public boolean DBa() {
        return HqC.A1Z(this);
    }
}
