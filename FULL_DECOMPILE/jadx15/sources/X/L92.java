package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L92 extends 3DF {
    public 1PS A00;
    public L91 A01;
    public final BitSet A02;
    public final String[] A03;

    public L92(1PS r5, L91 l91) {
        super(l91, r5, 0);
        this.A03 = new String[]{"colorScheme", "fbUserSession", "textColor", "textStyle"};
        BitSet bitSetA0y = Fv3.A0y(4);
        this.A02 = bitSetA0y;
        this.A01 = l91;
        this.A00 = r5;
        bitSetA0y.clear();
    }

    /* JADX INFO: renamed from: A23, reason: merged with bridge method [inline-methods] */
    public L91 A22() {
        ANS.A1C(this, this.A02, this.A03, 4);
        return this.A01;
    }

    public void A24(FbUserSession fbUserSession) {
        this.A01.A02 = fbUserSession;
        this.A02.set(1);
    }

    public void A25(5Dq r3) {
        this.A01.A03 = r3;
        this.A02.set(2);
    }

    public void A26(20V r3) {
        this.A01.A04 = r3;
        this.A02.set(3);
    }

    public void A27(MigColorScheme migColorScheme) {
        this.A01.A05 = migColorScheme;
        this.A02.set(0);
    }
}
