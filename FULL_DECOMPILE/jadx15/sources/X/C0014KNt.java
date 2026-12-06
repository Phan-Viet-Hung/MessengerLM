package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.KNt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0014KNt implements Q6w {
    public FbUserSession A00;
    public String A01;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public ImmutableList EJU(ImmutableList immutableList) throws 0Up {
        csz.A0n(immutableList);
        if (immutableList.isEmpty()) {
            return ImmutableList.of();
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        ArrayList arrayListA0z = 001.A0z();
        for (Object obj : immutableList) {
            Ndq ndq = ((Ndp) obj).A03;
            if (ndq != null) {
                Ndx ndxA00 = Ndt.A00(ndq);
                if (ndxA00 instanceof Ndx) {
                    User user = ndxA00.A00;
                    if (csz.areEqual(user.A18, this.A01) || user.A0D() || user.A0t.A00(74)) {
                    }
                } else if (!(ndxA00 instanceof Ngc) && !(ndxA00 instanceof OQM) && !(ndxA00 instanceof OQJ) && !(ndxA00 instanceof OQI) && !(ndxA00 instanceof OQH) && !(ndxA00 instanceof OQL) && !(ndxA00 instanceof OQK) && !(ndxA00 instanceof OQG)) {
                    throw 18k.A1A();
                }
            }
            arrayListA0z.add(obj);
        }
        return 393.A01(builder, arrayListA0z);
    }
}
