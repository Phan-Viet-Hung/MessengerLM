package X;

import java.util.List;

/* JADX INFO: renamed from: X.MPt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4444MPt {
    public int A00;
    public String A01;
    public String A02;
    public String A03;
    public List A04;
    public C5152Mhr A05;
    public boolean A06;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4444MPt) {
                C4444MPt c4444MPt = (C4444MPt) obj;
                if (this.A00 != c4444MPt.A00 || !this.A02.equals(c4444MPt.A02) || !this.A03.equals(c4444MPt.A03) || !csz.areEqual(this.A01, c4444MPt.A01) || !csz.areEqual(this.A05, c4444MPt.A05) || !this.A04.equals(c4444MPt.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A04, (((002.A06(this.A03, 002.A06(this.A02, this.A00 * 31)) + 18o.A03(this.A01)) * 31) + 18l.A04(this.A05)) * 31);
    }

    public String toString() {
        int i = this.A00;
        String str = this.A02;
        String str2 = this.A03;
        String str3 = this.A01;
        C5152Mhr c5152Mhr = this.A05;
        List list = this.A04;
        StringBuilder sbA0s = 001.A0s(i, "SearchCitation(id=");
        sbA0s.append(", title=");
        sbA0s.append(str);
        sbA0s.append(", url=");
        sbA0s.append(str2);
        sbA0s.append(", displayName=");
        sbA0s.append(str3);
        sbA0s.append(", favicon=");
        sbA0s.append(c5152Mhr);
        return 18n.A0U(list, ", sources=", sbA0s);
    }
}
