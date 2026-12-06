package X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.KNv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0016KNv implements Q6w {
    public FbUserSession A00;
    public String A01;

    public ImmutableList EJU(ImmutableList immutableList) {
        csz.A0n(immutableList);
        ArrayList arrayListA0z = 001.A0z();
        for (Object obj : immutableList) {
            Ndp ndp = (Ndp) obj;
            String str = this.A01;
            csz.A0p(ndp);
            ANS.A1I(str, ndp.A02().A02(), obj, arrayListA0z);
        }
        return ImmutableList.copyOf(arrayListA0z);
    }
}
