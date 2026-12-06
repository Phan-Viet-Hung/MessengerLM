package X;

/* JADX INFO: renamed from: X.MbB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4759MbB {
    public final String A00;
    public final String A01;

    public C4759MbB(String str, String str2) {
        csz.A0o(str2);
        this.A00 = str;
        this.A01 = str2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4759MbB) {
                C4759MbB c4759MbB = (C4759MbB) obj;
                if (!this.A00.equals(c4759MbB.A00) || !this.A01.equals(c4759MbB.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A01, 18k.A0A(this.A00));
    }

    public String toString() {
        return AbstractC1600L6t.A12("RichResponseCodeBlock(code=", this.A00, ", type=", this.A01);
    }
}
