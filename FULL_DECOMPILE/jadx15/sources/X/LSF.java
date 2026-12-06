package X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LSF extends ct6 implements InterfaceC6962Nar {
    @Override // X.InterfaceC6962Nar
    public /* bridge */ /* synthetic */ InterfaceC6992NbL C8o() {
        5xB r1 = ((ct6) this).A00.CU8(-1367376598);
        if (r1 != null) {
            return new LS9(r1);
        }
        return null;
    }

    @Override // X.InterfaceC6962Nar
    public String Ccb() {
        return ((ct6) this).A00.CU7(1858938707);
    }

    @Override // X.InterfaceC6962Nar
    public ImmutableList CnZ() {
        ImmutableList immutableListCt7 = ((ct6) this).A00.Ct7(-948399753);
        ArrayList arrayListA02 = 39B.A02(immutableListCt7);
        Iterator it = immutableListCt7.iterator();
        while (it.hasNext()) {
            arrayListA02.add(new LSB(4HW.A0J(it)));
        }
        return ImmutableList.copyOf(arrayListA02);
    }

    @Override // X.InterfaceC6962Nar
    public ImmutableList CvL() {
        ImmutableList immutableListCt7 = ((ct6) this).A00.Ct7(1569698970);
        ArrayList arrayListA02 = 39B.A02(immutableListCt7);
        Iterator it = immutableListCt7.iterator();
        while (it.hasNext()) {
            arrayListA02.add(new LSC(4HW.A0J(it)));
        }
        return ImmutableList.copyOf(arrayListA02);
    }

    @Override // X.InterfaceC6962Nar
    public String CvO() {
        return ((ct6) this).A00.CU7(1358109507);
    }

    @Override // X.InterfaceC6962Nar
    public ImmutableList DCp() {
        ImmutableList immutableListCt7 = ((ct6) this).A00.Ct7(1126713837);
        ArrayList arrayListA02 = 39B.A02(immutableListCt7);
        Iterator it = immutableListCt7.iterator();
        while (it.hasNext()) {
            arrayListA02.add(new LSE(4HW.A0J(it)));
        }
        return ImmutableList.copyOf(arrayListA02);
    }
}
