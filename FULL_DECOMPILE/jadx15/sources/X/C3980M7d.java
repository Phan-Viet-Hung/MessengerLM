package X;

/* JADX INFO: renamed from: X.M7d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3980M7d extends AbstractC4347MLs {
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C3980M7d) {
                C3980M7d c3980M7d = (C3980M7d) obj;
                if (!csz.areEqual(this.A04, c3980M7d.A04) || !csz.areEqual(this.A03, c3980M7d.A03) || !csz.areEqual(this.A00, c3980M7d.A00) || !csz.areEqual(this.A02, c3980M7d.A02) || !csz.areEqual(this.A01, c3980M7d.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A01, (((002.A06(this.A03, 18k.A0A(this.A04)) + 18o.A03(this.A00)) * 31) + 4HW.A07(this.A02)) * 31);
    }

    public String toString() {
        String str = this.A04;
        String str2 = this.A03;
        String str3 = this.A00;
        String str4 = this.A02;
        String str5 = this.A01;
        StringBuilder sbA0w = 001.A0w("PlaceEntity(placeId=", str);
        AbstractC1604L6x.A14(", name=", str2, str3, sbA0w);
        sbA0w.append(", motivation=");
        sbA0w.append(str4);
        return 4HX.A0l(", key=", str5, sbA0w);
    }
}
