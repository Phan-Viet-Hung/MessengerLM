package X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: X.LMi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1959LMi extends ct6 implements InterfaceC6955Nak {
    @Override // X.InterfaceC6955Nak
    public ImmutableList BUN() {
        ImmutableList immutableListCt7 = ((ct6) this).A00.Ct7(1109244276);
        ArrayList arrayListA02 = 39B.A02(immutableListCt7);
        Iterator it = immutableListCt7.iterator();
        while (it.hasNext()) {
            arrayListA02.add(new C1955LMe(4HW.A0J(it)));
        }
        return ImmutableList.copyOf(arrayListA02);
    }

    @Override // X.InterfaceC6955Nak
    public ImmutableList Bor() {
        ImmutableList immutableListCt7 = ((ct6) this).A00.Ct7(1023250802);
        ArrayList arrayListA02 = 39B.A02(immutableListCt7);
        Iterator it = immutableListCt7.iterator();
        while (it.hasNext()) {
            arrayListA02.add(new C1956LMf(4HW.A0J(it)));
        }
        return ImmutableList.copyOf(arrayListA02);
    }

    @Override // X.InterfaceC6955Nak
    public ImmutableList CA7() {
        ImmutableList immutableListCt7 = ((ct6) this).A00.Ct7(1418903588);
        ArrayList arrayListA02 = 39B.A02(immutableListCt7);
        Iterator it = immutableListCt7.iterator();
        while (it.hasNext()) {
            arrayListA02.add(new C1957LMg(4HW.A0J(it)));
        }
        return ImmutableList.copyOf(arrayListA02);
    }

    @Override // X.InterfaceC6955Nak
    public ImmutableList CmW() {
        ImmutableList immutableListCt7 = ((ct6) this).A00.Ct7(1312907938);
        ArrayList arrayListA02 = 39B.A02(immutableListCt7);
        Iterator it = immutableListCt7.iterator();
        while (it.hasNext()) {
            arrayListA02.add(new C1958LMh(4HW.A0J(it)));
        }
        return ImmutableList.copyOf(arrayListA02);
    }

    @Override // X.InterfaceC6955Nak
    public boolean DwY() {
        return ((ct6) this).A00.BHu(-1249853396);
    }

    @Override // X.InterfaceC6955Nak
    public String getName() {
        return HqC.A13(this);
    }
}
