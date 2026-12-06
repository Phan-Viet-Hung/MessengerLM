package X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LTS extends ct6 implements InterfaceC6971Nb0 {
    @Override // X.InterfaceC6971Nb0
    public int BB4() {
        return ((ct6) this).A00.BHx(-858436490);
    }

    @Override // X.InterfaceC6971Nb0
    public int C9r() {
        return ((ct6) this).A00.BHx(-304653317);
    }

    @Override // X.InterfaceC6971Nb0
    public int CI9() {
        return ((ct6) this).A00.BHx(1517652841);
    }

    @Override // X.InterfaceC6971Nb0
    public ImmutableList Chu() {
        ImmutableList immutableListCt7 = ((ct6) this).A00.Ct7(-54420295);
        ArrayList arrayListA02 = 39B.A02(immutableListCt7);
        Iterator it = immutableListCt7.iterator();
        while (it.hasNext()) {
            arrayListA02.add(new LTR(4HW.A0J(it)));
        }
        return ImmutableList.copyOf(arrayListA02);
    }

    @Override // X.InterfaceC6971Nb0
    public boolean Dkh() {
        return ((ct6) this).A00.hasFieldValue(-858436490);
    }

    @Override // X.InterfaceC6971Nb0
    public boolean DnW() {
        return ((ct6) this).A00.hasFieldValue(-304653317);
    }

    @Override // X.InterfaceC6971Nb0
    public boolean Dnm() {
        return ((ct6) this).A00.hasFieldValue(1517652841);
    }
}
