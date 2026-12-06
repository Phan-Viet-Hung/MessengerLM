package X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: X.LSo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2121LSo extends ct6 implements InterfaceC6910Na1 {
    @Override // X.InterfaceC6910Na1
    public EnumC4213MGg BFJ() {
        return (EnumC4213MGg) ((ct6) this).A00.CU4(50511102, EnumC4213MGg.A02);
    }

    @Override // X.InterfaceC6910Na1
    public String BFR() {
        return ((ct6) this).A00.CU7(1915030487);
    }

    @Override // X.InterfaceC6910Na1
    public ImmutableList DC9() {
        ImmutableList immutableListCt7 = ((ct6) this).A00.Ct7(-1525319953);
        ArrayList arrayListA02 = 39B.A02(immutableListCt7);
        Iterator it = immutableListCt7.iterator();
        while (it.hasNext()) {
            arrayListA02.add(new C2120LSn(4HW.A0J(it)));
        }
        return ImmutableList.copyOf(arrayListA02);
    }
}
