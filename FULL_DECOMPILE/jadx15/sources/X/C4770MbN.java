package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MbN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4770MbN {
    public static final C4770MbN A02;
    public int A00;
    public int A01;

    static {
        C4770MbN c4770MbN = new C4770MbN();
        c4770MbN.A00 = 10;
        c4770MbN.A01 = 10;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = c4770MbN;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4770MbN) {
                C4770MbN c4770MbN = (C4770MbN) obj;
                if (this.A00 != c4770MbN.A00 || this.A01 != c4770MbN.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A00 * 31) + this.A01;
    }

    public String toString() {
        return 0SF.A0q("ArenaStakeRules(amountStep=", ", sliderStep=", ")", this.A00, this.A01);
    }
}
