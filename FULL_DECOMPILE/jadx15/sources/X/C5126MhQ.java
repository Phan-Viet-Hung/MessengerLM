package X;

import java.util.Set;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MhQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5126MhQ {
    public C6236N7p A00;
    public C6236N7p A01;
    public Set A02;
    public boolean A03;

    public C5126MhQ() {
        QJZ qjz = QJZ.A00;
        this.A00 = null;
        this.A01 = null;
        this.A02 = qjz;
        this.A03 = true;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static final C5126MhQ A00(C6236N7p c6236N7p, C6236N7p c6236N7p2, Set set, boolean z) {
        csz.A0f(set);
        C5126MhQ c5126MhQ = new C5126MhQ();
        c5126MhQ.A00 = c6236N7p;
        c5126MhQ.A01 = c6236N7p2;
        c5126MhQ.A02 = set;
        c5126MhQ.A03 = z;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5126MhQ;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5126MhQ) {
                C5126MhQ c5126MhQ = (C5126MhQ) obj;
                if (!csz.areEqual(this.A00, c5126MhQ.A00) || !csz.areEqual(this.A01, c5126MhQ.A01) || !csz.areEqual(this.A02, c5126MhQ.A02) || this.A03 != c5126MhQ.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A03, 002.A05(this.A02, ((002.A04(this.A00) * 31) + 18l.A04(this.A01)) * 31));
    }

    public String toString() {
        C6236N7p c6236N7p = this.A00;
        C6236N7p c6236N7p2 = this.A01;
        Set set = this.A02;
        boolean z = this.A03;
        StringBuilder sbA0t = 001.A0t(c6236N7p, "AutoplayState(currentPlayingIndex=");
        sbA0t.append(", nextToPlay=");
        sbA0t.append(c6236N7p2);
        sbA0t.append(", completedItems=");
        sbA0t.append(set);
        return 7Bt.A0w(", isEnabled=", sbA0t, z);
    }
}
