package X;

/* JADX INFO: renamed from: X.MNm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4385MNm {
    public MPS A00;
    public Integer A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4385MNm) {
                C4385MNm c4385MNm = (C4385MNm) obj;
                if (!csz.areEqual(this.A01, c4385MNm.A01) || !csz.areEqual(this.A00, c4385MNm.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (002.A04(this.A01) * 31) + 18l.A04(this.A00);
    }

    public String toString() {
        return 18n.A0U(this.A00, ", llmSummary=", 001.A0t(this.A01, "ReviewsSummaryData(count="));
    }
}
