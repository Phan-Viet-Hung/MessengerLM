package X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LPB extends ct6 implements DgM {
    public ImmutableList BBe() {
        ImmutableList immutableListCt7 = ((ct6) this).A00.Ct7(241352577);
        ArrayList arrayListA02 = 39B.A02(immutableListCt7);
        Iterator it = immutableListCt7.iterator();
        while (it.hasNext()) {
            arrayListA02.add(new LPA(4HW.A0J(it)));
        }
        return ImmutableList.copyOf(arrayListA02);
    }

    public EnumC4158MEc BWv() {
        return (EnumC4158MEc) ((ct6) this).A00.CU4(-962590849, EnumC4158MEc.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
    }
}
