package X;

/* JADX INFO: renamed from: X.MPl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4436MPl {
    public int A00;
    public Integer A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4436MPl) {
                C4436MPl c4436MPl = (C4436MPl) obj;
                if (this.A00 != c4436MPl.A00 || !csz.areEqual(this.A03, c4436MPl.A03) || !csz.areEqual(this.A05, c4436MPl.A05) || !csz.areEqual(this.A04, c4436MPl.A04) || !csz.areEqual(this.A02, c4436MPl.A02) || !csz.areEqual(this.A01, c4436MPl.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((002.A06(this.A05, 002.A06(this.A03, this.A00 * 31)) + 18o.A03(this.A04)) * 31) + 18o.A03(this.A02)) * 31) + 18l.A04(this.A01);
    }

    public String toString() {
        int i = this.A00;
        String str = this.A03;
        String str2 = this.A05;
        String str3 = this.A04;
        String str4 = this.A02;
        Integer num = this.A01;
        StringBuilder sbA0s = 001.A0s(i, "VoiceItem(index=");
        sbA0s.append(", id=");
        AbstractC1604L6x.A1C(str, str2, sbA0s);
        AbstractC1604L6x.A18(", imageUri=", str3, str4, sbA0s);
        return 18n.A0U(num, ", backgroundColor=", sbA0s);
    }
}
