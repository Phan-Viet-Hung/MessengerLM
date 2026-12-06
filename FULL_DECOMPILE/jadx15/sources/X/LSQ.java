package X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LSQ extends ct6 implements InterfaceC6954Naj {
    @Override // X.InterfaceC6954Naj
    public int B6I() {
        return ((ct6) this).A00.BHx(-2123949567);
    }

    @Override // X.InterfaceC6954Naj
    public ImmutableList BeW() {
        ImmutableList immutableListCt7 = ((ct6) this).A00.Ct7(-1291329255);
        ArrayList arrayListA02 = 39B.A02(immutableListCt7);
        Iterator it = immutableListCt7.iterator();
        while (it.hasNext()) {
            arrayListA02.add(new LSP(4HW.A0J(it)));
        }
        return ImmutableList.copyOf(arrayListA02);
    }

    @Override // X.InterfaceC6954Naj
    public int Bse() {
        return ((ct6) this).A00.BHx(1238840114);
    }

    @Override // X.InterfaceC6954Naj
    public boolean DkX() {
        return ((ct6) this).A00.hasFieldValue(-2123949567);
    }

    @Override // X.InterfaceC6954Naj
    public boolean Dm3() {
        return ((ct6) this).A00.hasFieldValue(1238840114);
    }
}
