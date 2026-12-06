package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MbX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4780MbX {
    public String A01 = "";
    public boolean A02 = true;
    public String A00 = "";

    public C4780MbX() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4780MbX) {
                C4780MbX c4780MbX = (C4780MbX) obj;
                if (!csz.areEqual(this.A01, c4780MbX.A01) || this.A02 != c4780MbX.A02 || !csz.areEqual(this.A00, c4780MbX.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A00, 2n6.A03(this.A02, 18k.A0A(this.A01)));
    }

    public String toString() {
        String str = this.A01;
        boolean z = this.A02;
        String str2 = this.A00;
        StringBuilder sbA0w = 001.A0w("ErrorInfo(errorMessage=", str);
        sbA0w.append(", canRetry=");
        sbA0w.append(z);
        return 4HX.A0l(", errorDescription=", str2, sbA0w);
    }
}
