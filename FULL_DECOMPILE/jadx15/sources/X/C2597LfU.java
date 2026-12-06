package X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.AbstractCollection;
import java.util.BitSet;

/* JADX INFO: renamed from: X.LfU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2597LfU extends 3DF {
    public C3734Lxt A00;
    public 1PS A01;
    public BitSet A02;
    public String[] A03;

    public static void A02(C2597LfU c2597LfU, AbstractCollection abstractCollection) {
        3DF.A03(c2597LfU.A02, c2597LfU.A03);
        c2597LfU.A0B();
        C3734Lxt c3734Lxt = c2597LfU.A00;
        if (c3734Lxt != null) {
            abstractCollection.add(c3734Lxt);
        }
    }

    public /* bridge */ /* synthetic */ 1Jx A22() {
        3DF.A03(this.A02, this.A03);
        A0B();
        return this.A00;
    }

    public void A23(int i) {
        this.A00.A01 = i;
        this.A02.set(1);
    }

    public void A24(FbUserSession fbUserSession) {
        this.A00.A02 = fbUserSession;
        this.A02.set(0);
    }
}
