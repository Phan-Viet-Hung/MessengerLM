package X;

import java.util.List;

/* JADX INFO: renamed from: X.Mbm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4795Mbm {
    public final MGY A00;
    public final MGV A01;
    public final String A02;
    public final List A03;

    public C4795Mbm(MGY mgy, MGV mgv, String str, List list) {
        csz.A0n(str);
        this.A02 = str;
        this.A03 = list;
        this.A01 = mgv;
        this.A00 = mgy;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4795Mbm) {
                C4795Mbm c4795Mbm = (C4795Mbm) obj;
                if (!this.A02.equals(c4795Mbm.A02) || !csz.areEqual(this.A03, c4795Mbm.A03) || this.A01 != c4795Mbm.A01 || this.A00 != c4795Mbm.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((18k.A0A(this.A02) + 002.A04(this.A03)) * 31) + 002.A04(this.A01)) * 31) + 18l.A04(this.A00);
    }

    public String toString() {
        String str = this.A02;
        List list = this.A03;
        MGV mgv = this.A01;
        MGY mgy = this.A00;
        StringBuilder sbA0w = 001.A0w("NuxStringData(text=", str);
        AbstractC1604L6x.A10(list, mgv, ", embeddedLinks=", sbA0w);
        return 18n.A0U(mgy, ", textColor=", sbA0w);
    }
}
