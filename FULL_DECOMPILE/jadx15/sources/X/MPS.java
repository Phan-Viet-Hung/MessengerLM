package X;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MPS {
    public String A00;
    public List A01;
    public List A02;
    public List A03;
    public List A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MPS) {
                MPS mps = (MPS) obj;
                if (!csz.areEqual(this.A00, mps.A00) || !csz.areEqual(this.A02, mps.A02) || !csz.areEqual(this.A01, mps.A01) || !csz.areEqual(this.A03, mps.A03) || !csz.areEqual(this.A04, mps.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((18o.A03(this.A00) * 31) + 002.A04(this.A02)) * 31) + 002.A04(this.A01)) * 31) + 002.A04(this.A03)) * 31) + 18l.A04(this.A04);
    }

    public String toString() {
        String str = this.A00;
        List list = this.A02;
        List list2 = this.A01;
        List list3 = this.A03;
        List list4 = this.A04;
        StringBuilder sbA0w = 001.A0w("ReviewsLlmSummaryData(summary=", str);
        sbA0w.append(", hasAttributes=");
        sbA0w.append(list);
        sbA0w.append(", doesNotHaveAttributes=");
        sbA0w.append(list2);
        sbA0w.append(", offerings=");
        sbA0w.append(list3);
        return 18n.A0U(list4, ", sentiment=", sbA0w);
    }
}
