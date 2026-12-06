package X;

/* JADX INFO: renamed from: X.MhG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5116MhG {
    public final int A00;
    public final String A01;
    public final boolean A02;

    public C5116MhG(String str, int i, boolean z) {
        this.A01 = str;
        this.A00 = i;
        this.A02 = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5116MhG) {
                C5116MhG c5116MhG = (C5116MhG) obj;
                if (!csz.areEqual(this.A01, c5116MhG.A01) || this.A00 != c5116MhG.A00 || this.A02 != c5116MhG.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A02, ((18o.A03(this.A01) * 31) + this.A00) * 31);
    }

    public String toString() {
        String str = this.A01;
        int i = this.A00;
        boolean z = this.A02;
        StringBuilder sbA0w = 001.A0w("CaptionWidthState(resetKey=", str);
        sbA0w.append(", maxNaturalWidthPx=");
        sbA0w.append(i);
        return 7Bt.A0w(", isInitialized=", sbA0w, z);
    }

    public C5116MhG() {
        this(null, 0, false);
    }
}
