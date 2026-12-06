package X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MT4 {
    public static final C3981M7e A00(LJK ljk, String str) {
        Object next;
        String strA12;
        String strA13;
        String strA14 = 4HW.A12(ljk.A0F("display_name"));
        if (strA14.length() > 0) {
            String string = ljk.A0C("entity_type", MFH.UNSET_OR_UNRECOGNIZED_ENUM_VALUE).toString();
            Iterator it = MCW.A00.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!csz.areEqual(((MCW) next).serverValue, string));
            MCW mcw = (MCW) next;
            if (mcw != null) {
                ImmutableList immutableListA08 = ljk.A08("entity_ids");
                if (immutableListA08 == null) {
                    immutableListA08 = ImmutableList.of();
                }
                ArrayList arrayListA02 = 39B.A02(immutableListA08);
                Iterator it2 = immutableListA08.iterator();
                while (it2.hasNext()) {
                    arrayListA02.add(39F.A0B(it2));
                }
                ArrayList arrayListA0z = 001.A0z();
                Iterator it3 = arrayListA02.iterator();
                while (it3.hasNext()) {
                    7Bu.A1A(arrayListA0z, it3);
                }
                List listA1K = QJb.A1K(arrayListA0z);
                if (!listA1K.isEmpty()) {
                    String strA0E = ljk.A0E("account_id");
                    if (strA0E == null || (strA12 = 4HW.A12(strA0E)) == null || strA12.length() <= 0) {
                        strA12 = null;
                    }
                    String strA0E2 = ljk.A0E("ads_manager_url");
                    if (strA0E2 == null || (strA13 = 4HW.A12(strA0E2)) == null || strA13.length() <= 0) {
                        strA13 = null;
                    }
                    C3981M7e c3981M7e = new C3981M7e();
                    c3981M7e.A03 = strA14;
                    c3981M7e.A00 = mcw;
                    c3981M7e.A05 = listA1K;
                    c3981M7e.A01 = strA12;
                    c3981M7e.A02 = strA13;
                    c3981M7e.A04 = str;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c3981M7e;
                }
            }
        }
        return null;
    }
}
