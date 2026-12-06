package X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: X.LMk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1961LMk extends ct6 implements InterfaceC6972Nb1 {
    @Override // X.InterfaceC6972Nb1
    public ImmutableList Awi() {
        return ((ct6) this).A00.Ct6(-1422653284);
    }

    @Override // X.InterfaceC6972Nb1
    public long BfD() {
        return ((ct6) this).A00.BHy(766686014);
    }

    @Override // X.InterfaceC6972Nb1
    public String BzO() {
        return ((ct6) this).A00.CU7(757376421);
    }

    @Override // X.InterfaceC6972Nb1
    public ImmutableList CI7() {
        ImmutableList immutableListCt7 = ((ct6) this).A00.Ct7(1596155767);
        ArrayList arrayListA02 = 39B.A02(immutableListCt7);
        Iterator it = immutableListCt7.iterator();
        while (it.hasNext()) {
            arrayListA02.add(new C1954LMd(4HW.A0J(it)));
        }
        return ImmutableList.copyOf(arrayListA02);
    }

    @Override // X.InterfaceC6972Nb1
    public /* bridge */ /* synthetic */ NUA DRa() {
        5xB r1 = ((ct6) this).A00.CU8(-1249574770);
        if (r1 != null) {
            return new C1960LMj(r1);
        }
        return null;
    }

    @Override // X.InterfaceC6972Nb1
    public String getId() {
        return 7Bs.A0r(this);
    }

    @Override // X.InterfaceC6972Nb1
    public String getName() {
        return HqC.A13(this);
    }

    @Override // X.InterfaceC6972Nb1
    public String getTag() {
        return ((ct6) this).A00.CU7(114586);
    }
}
