package X;

import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LOG extends ct6 implements InterfaceC6985NbE {
    @Override // X.InterfaceC6985NbE
    public String BVl() {
        return HqF.A0T(this);
    }

    @Override // X.InterfaceC6985NbE
    public String BXa() {
        return ((ct6) this).A00.CU7(-1469574260);
    }

    @Override // X.InterfaceC6985NbE
    public int BYW() {
        return ((ct6) this).A00.BHx(-804287248);
    }

    @Override // X.InterfaceC6985NbE
    public String BYg() {
        return ((ct6) this).A00.CU6(GraphQLStringDefUtil.A00(), "GraphQLLDPDurationType", 140662533);
    }

    @Override // X.InterfaceC6985NbE
    public ImmutableList Bx7() {
        ImmutableList immutableListCt7 = ((ct6) this).A00.Ct7(-1185250696);
        ArrayList arrayListA02 = 39B.A02(immutableListCt7);
        Iterator it = immutableListCt7.iterator();
        while (it.hasNext()) {
            arrayListA02.add(new LOB(4HW.A0J(it)));
        }
        return ImmutableList.copyOf(arrayListA02);
    }

    @Override // X.InterfaceC6985NbE
    public /* bridge */ /* synthetic */ NV5 CWo() {
        5xB r1 = ((ct6) this).A00.CU8(3433103);
        if (r1 != null) {
            return new LOE(r1);
        }
        return null;
    }

    @Override // X.InterfaceC6985NbE
    public /* bridge */ /* synthetic */ NYW Cgq() {
        5xB r1 = ((ct6) this).A00.CU8(106934601);
        if (r1 != null) {
            return new LOF(r1);
        }
        return null;
    }

    @Override // X.InterfaceC6985NbE
    public String Cgy() {
        return ((ct6) this).A00.CU6(GraphQLStringDefUtil.A00(), "GraphQLLDPPriceType", -1463157648);
    }

    @Override // X.InterfaceC6985NbE
    public int DIV() {
        return ((ct6) this).A00.BHx(-626751400);
    }

    @Override // X.InterfaceC6985NbE
    public String getId() {
        return 7Bs.A0r(this);
    }

    @Override // X.InterfaceC6985NbE
    public String getName() {
        return HqC.A13(this);
    }

    @Override // X.InterfaceC6985NbE
    public boolean isShown() {
        return ((ct6) this).A00.BHu(124382652);
    }
}
