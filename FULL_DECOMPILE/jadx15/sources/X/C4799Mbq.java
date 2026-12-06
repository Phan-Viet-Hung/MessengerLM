package X;

/* JADX INFO: renamed from: X.Mbq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4799Mbq {
    public final MEK A00;
    public final String A01;
    public final String A02;
    public final boolean A03;
    public final String A04;

    public C4799Mbq(MEK mek, String str, String str2, String str3, boolean z) {
        csz.A0f(str2);
        this.A00 = mek;
        this.A02 = str;
        this.A04 = str2;
        this.A03 = z;
        this.A01 = str3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4799Mbq) {
                C4799Mbq c4799Mbq = (C4799Mbq) obj;
                if (this.A00 != c4799Mbq.A00 || !this.A02.equals(c4799Mbq.A02) || !this.A04.equals(c4799Mbq.A04) || this.A03 != c4799Mbq.A03 || !csz.areEqual(this.A01, c4799Mbq.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A03(this.A03, 002.A06(this.A04, 002.A06(this.A02, 18k.A07(this.A00)))) + 18o.A03(this.A01);
    }

    public String toString() {
        MEK mek = this.A00;
        String str = this.A02;
        String str2 = this.A04;
        boolean z = this.A03;
        String str3 = this.A01;
        StringBuilder sbA0t = 001.A0t(mek, "SectionMetadata(loadingState=");
        sbA0t.append(", sectionId=");
        AbstractC1604L6x.A1C(str, str2, sbA0t);
        sbA0t.append(", hasNextPage=");
        sbA0t.append(z);
        return 4HX.A0l(", afterCursor=", str3, sbA0t);
    }
}
