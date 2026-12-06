package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mbn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4796Mbn {
    public long A00;
    public long A01;
    public long A02;
    public long A03;

    public C4796Mbn() {
        long jA07 = ANS.A07();
        this.A02 = jA07;
        this.A03 = jA07;
        this.A00 = jA07;
        this.A01 = jA07;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4796Mbn) {
                C4796Mbn c4796Mbn = (C4796Mbn) obj;
                if (this.A02 != c4796Mbn.A02 || this.A03 != c4796Mbn.A03 || this.A00 != c4796Mbn.A00 || this.A01 != c4796Mbn.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A03(this.A01, 002.A02(this.A00, 002.A02(this.A03, 002.A01(this.A02))));
    }

    public String toString() {
        return 0SF.A1H("CornerRadiusShape(topLeft=", 1S9.A09(this.A02), ", topRight=", 1S9.A09(this.A03), ", bottomLeft=", 1S9.A09(this.A00), ", bottomRight=", 1S9.A09(this.A01), ")");
    }
}
