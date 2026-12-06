package X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;

/* JADX INFO: renamed from: X.LfM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2589LfM extends 3DF {
    public 1PS A00;
    public C3753LyC A01;
    public BitSet A02;
    public String[] A03;

    public /* bridge */ /* synthetic */ 1Jx A22() {
        Fv6.A1D(this, this.A02, this.A03);
        return this.A01;
    }

    public void A23(FbUserSession fbUserSession) {
        this.A01.A04 = fbUserSession;
        this.A02.set(0);
    }
}
