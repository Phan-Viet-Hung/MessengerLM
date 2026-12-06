package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableMap;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: X.KNq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0011KNq implements Q6w {
    public FbUserSession A00;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public ImmutableList EJU(ImmutableList immutableList) throws 0Up {
        csz.A0q(immutableList, 0);
        ImmutableList.Builder builder = ImmutableList.builder();
        ArrayList arrayListA0z = 001.A0z();
        Iterator it = immutableList.iterator();
        while (it.hasNext()) {
            PEs pEs = (PEs) it.next();
            ImmutableList.Builder builder2 = ImmutableList.builder();
            ImmutableList immutableList2 = pEs.A01;
            ArrayList arrayListA0z2 = 001.A0z();
            for (Object obj : immutableList2) {
                Ndq ndq = (Ndq) obj;
                csz.A0p(ndq);
                Ndx ndxA00 = Ndt.A00(ndq);
                if (ndxA00 instanceof Ndx) {
                    User user = ndxA00.A00;
                    if (!csz.areEqual(user.A18, this.A00.A00) && !user.A0D() && !user.A0t.A00(74)) {
                        arrayListA0z2.add(obj);
                    }
                } else if (!(ndxA00 instanceof Ngc) && !(ndxA00 instanceof OQM) && !(ndxA00 instanceof OQJ) && !(ndxA00 instanceof OQI) && !(ndxA00 instanceof OQH) && !(ndxA00 instanceof OQL) && !(ndxA00 instanceof OQK) && !(ndxA00 instanceof OQG)) {
                    throw 18k.A1A();
                }
            }
            ImmutableList immutableListA01 = 393.A01(builder2, arrayListA0z2);
            if (!immutableListA01.isEmpty()) {
                arrayListA0z.add(new PEs(pEs.A00, immutableListA01, RegularImmutableMap.A03, (Integer) null, (Integer) null, pEs.A05, false));
            }
        }
        return 393.A01(builder, arrayListA0z);
    }
}
