package X;

/* JADX INFO: renamed from: X.LzO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3826LzO extends AbstractC4281MJe {
    public C2495Ld6 A00;
    public C5158Mhx A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C3826LzO) {
                C3826LzO c3826LzO = (C3826LzO) obj;
                if (!csz.areEqual(this.A00, c3826LzO.A00) || !csz.areEqual(this.A01, c3826LzO.A01) || !csz.areEqual(this.A02, c3826LzO.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A02, 002.A05(this.A01, 18k.A07(this.A00)));
    }
}
