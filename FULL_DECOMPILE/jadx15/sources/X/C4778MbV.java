package X;

import java.util.List;

/* JADX INFO: renamed from: X.MbV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4778MbV {
    public final String A00;
    public final List A01;
    public final boolean A02;

    public C4778MbV(String str, List list, boolean z) {
        csz.A0n(str);
        csz.A0o(list);
        this.A00 = str;
        this.A01 = list;
        this.A02 = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4778MbV) {
                C4778MbV c4778MbV = (C4778MbV) obj;
                if (!this.A00.equals(c4778MbV.A00) || !this.A01.equals(c4778MbV.A01) || this.A02 != c4778MbV.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A02, 002.A05(this.A01, 18k.A0A(this.A00)));
    }

    public String toString() {
        String str = this.A00;
        List list = this.A01;
        boolean z = this.A02;
        StringBuilder sbA0w = 001.A0w("ImagineCanvasGeneratedMediaResult(prompt=", str);
        sbA0w.append(", images=");
        sbA0w.append(list);
        return 7Bt.A0w(", isExistingMedia=", sbA0w, z);
    }
}
