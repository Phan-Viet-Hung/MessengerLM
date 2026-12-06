package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MOH {
    public int A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MOH) {
                MOH moh = (MOH) obj;
                if (!csz.areEqual(this.A01, moh.A01) || this.A00 != moh.A00 || !csz.areEqual(this.A02, moh.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((18k.A0A(this.A01) + this.A00) * 31) + 18o.A03(this.A02);
    }

    public String toString() {
        String str = this.A01;
        int i = this.A00;
        String str2 = this.A02;
        StringBuilder sbA0w = 001.A0w("EmuFlashRequest(prompt=", str);
        sbA0w.append(", flashSessionId=");
        sbA0w.append(i);
        return 4HX.A0l(", promptRewriteType=", str2, sbA0w);
    }
}
