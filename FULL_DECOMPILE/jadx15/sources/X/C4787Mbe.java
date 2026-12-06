package X;

/* JADX INFO: renamed from: X.Mbe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4787Mbe {
    public final 7HS A00;
    public final C4795Mbm A01;
    public final C4795Mbm A02;

    public C4787Mbe(7HS r1, C4795Mbm c4795Mbm, C4795Mbm c4795Mbm2) {
        this.A00 = r1;
        this.A01 = c4795Mbm;
        this.A02 = c4795Mbm2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4787Mbe) {
                C4787Mbe c4787Mbe = (C4787Mbe) obj;
                if (this.A00 != c4787Mbe.A00 || !this.A01.equals(c4787Mbe.A01) || !csz.areEqual(this.A02, c4787Mbe.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A05(this.A01, 18k.A07(this.A00)) + 002.A04(this.A02);
    }

    public String toString() {
        7HS r1 = this.A00;
        C4795Mbm c4795Mbm = this.A01;
        C4795Mbm c4795Mbm2 = this.A02;
        StringBuilder sbA0t = 001.A0t(r1, "NuxSectionData(iconName=");
        sbA0t.append(", body=");
        sbA0t.append(c4795Mbm);
        return 18n.A0U(c4795Mbm2, ", header=", sbA0t);
    }
}
