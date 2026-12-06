package X;

/* JADX INFO: renamed from: X.Mb1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4749Mb1 {
    public final String A00;
    public final String A01;

    public C4749Mb1(String str, String str2) {
        csz.A0n(str);
        this.A01 = str;
        this.A00 = str2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4749Mb1) {
                C4749Mb1 c4749Mb1 = (C4749Mb1) obj;
                if (!this.A01.equals(c4749Mb1.A01) || !csz.areEqual(this.A00, c4749Mb1.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A0A(this.A01) + 18o.A03(this.A00);
    }

    public String toString() {
        return AbstractC1600L6t.A12("DisplayedCaption(text=", this.A01, ", resetKey=", this.A00);
    }
}
