package X;

/* JADX INFO: renamed from: X.MbK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4767MbK {
    public final int A00;
    public final C4768MbL A01;

    public C4767MbK(C4768MbL c4768MbL, int i) {
        this.A00 = i;
        this.A01 = c4768MbL;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4767MbK) {
                C4767MbK c4767MbK = (C4767MbK) obj;
                if (this.A00 != c4767MbK.A00 || !this.A01.equals(c4767MbK.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A01, this.A00 * 31);
    }

    public String toString() {
        return 18n.A0U(this.A01, ", suggestion=", 001.A0s(this.A00, "SuggestionStream(index="));
    }
}
