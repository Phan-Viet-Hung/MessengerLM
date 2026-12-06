package X;

import java.util.List;

/* JADX INFO: renamed from: X.M7e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3981M7e extends AbstractC4347MLs {
    public MCW A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public List A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C3981M7e) {
                C3981M7e c3981M7e = (C3981M7e) obj;
                if (!csz.areEqual(this.A03, c3981M7e.A03) || this.A00 != c3981M7e.A00 || !csz.areEqual(this.A05, c3981M7e.A05) || !csz.areEqual(this.A01, c3981M7e.A01) || !csz.areEqual(this.A02, c3981M7e.A02) || !csz.areEqual(this.A04, c3981M7e.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A04, (((002.A05(this.A05, 002.A05(this.A00, 18k.A0A(this.A03))) + 18o.A03(this.A01)) * 31) + 4HW.A07(this.A02)) * 31);
    }

    public String toString() {
        String str = this.A03;
        MCW mcw = this.A00;
        List list = this.A05;
        String str2 = this.A01;
        String str3 = this.A02;
        String str4 = this.A04;
        StringBuilder sbA0w = 001.A0w("AdsReferenceEntity(displayName=", str);
        sbA0w.append(", entityType=");
        sbA0w.append(mcw);
        sbA0w.append(", entityIds=");
        sbA0w.append(list);
        sbA0w.append(", accountId=");
        sbA0w.append(str2);
        sbA0w.append(", adsManagerUrl=");
        sbA0w.append(str3);
        return 4HX.A0l(", key=", str4, sbA0w);
    }
}
