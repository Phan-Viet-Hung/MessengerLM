package X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;

/* JADX INFO: renamed from: X.LfV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2598LfV extends 3DF {
    public C3757LyG A00;
    public 1PS A01;
    public BitSet A02;
    public String[] A03;

    public static C3757LyG A02(C2598LfV c2598LfV) {
        3DF.A03(c2598LfV.A02, c2598LfV.A03);
        c2598LfV.A0B();
        return c2598LfV.A00;
    }

    public /* bridge */ /* synthetic */ 1Jx A22() {
        return A02(this);
    }

    public void A23(int i) {
        this.A00.A02 = i;
        this.A02.set(1);
    }

    public void A24(FbUserSession fbUserSession) {
        this.A00.A04 = fbUserSession;
        this.A02.set(0);
    }
}
