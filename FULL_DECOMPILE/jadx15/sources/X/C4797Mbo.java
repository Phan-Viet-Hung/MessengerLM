package X;

/* JADX INFO: renamed from: X.Mbo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4797Mbo {
    public int A00;
    public C5307Mm5 A01;
    public boolean A02;
    public boolean A03;

    public static MJN A00(C4797Mbo c4797Mbo) {
        return (c4797Mbo.A03 || c4797Mbo.A02) ? NQC.A00 : NQB.A00;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4797Mbo) {
                C4797Mbo c4797Mbo = (C4797Mbo) obj;
                if (!csz.areEqual(this.A01, c4797Mbo.A01) || this.A00 != c4797Mbo.A00 || this.A03 != c4797Mbo.A03 || this.A02 != c4797Mbo.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A02, 2n6.A03(this.A03, (18k.A07(this.A01) + this.A00) * 31));
    }

    public String toString() {
        C5307Mm5 c5307Mm5 = this.A01;
        int i = this.A00;
        boolean z = this.A03;
        boolean z2 = this.A02;
        StringBuilder sbA0t = 001.A0t(c5307Mm5, "SectionTruncationInput(section=");
        sbA0t.append(", remainingChars=");
        sbA0t.append(i);
        sbA0t.append(", resultAlreadyHasSections=");
        sbA0t.append(z);
        return 7Bt.A0w(", isSingleSectionResponse=", sbA0t, z2);
    }
}
