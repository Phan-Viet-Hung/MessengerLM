package X;

import java.util.List;

/* JADX INFO: renamed from: X.MPv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4446MPv {
    public int A00;
    public Long A01;
    public Long A02;
    public String A03;
    public List A04;
    public List A05;
    public boolean A06;
    public boolean A07;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4446MPv) {
                C4446MPv c4446MPv = (C4446MPv) obj;
                if (!csz.areEqual(this.A03, c4446MPv.A03) || this.A00 != c4446MPv.A00 || !csz.areEqual(this.A05, c4446MPv.A05) || this.A07 != c4446MPv.A07 || !csz.A11() || this.A06 != c4446MPv.A06 || !csz.areEqual(this.A04, c4446MPv.A04) || !csz.areEqual(this.A02, c4446MPv.A02) || !csz.areEqual(this.A01, c4446MPv.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((002.A05(this.A04, 2n6.A03(this.A06, 2n6.A03(this.A07, 002.A05(this.A05, (18k.A0A(this.A03) + this.A00) * 31)) * 31)) + 002.A04(this.A02)) * 31) + 18l.A04(this.A01);
    }

    public String toString() {
        String str = this.A03;
        int i = this.A00;
        List list = this.A05;
        boolean z = this.A07;
        boolean z2 = this.A06;
        List list2 = this.A04;
        Long l = this.A02;
        Long l2 = this.A01;
        StringBuilder sbA0w = 001.A0w("ChartSeries(label=", str);
        sbA0w.append(", color=");
        sbA0w.append(i);
        sbA0w.append(", points=");
        sbA0w.append(list);
        sbA0w.append(", endpointDot=");
        sbA0w.append(z);
        sbA0w.append(", fillColor=");
        sbA0w.append((Object) null);
        sbA0w.append(", drawSinglePoint=");
        sbA0w.append(z2);
        sbA0w.append(", avatars=");
        sbA0w.append(list2);
        sbA0w.append(", timeWindowStart=");
        sbA0w.append(l);
        return 18n.A0U(l2, ", timeWindowEnd=", sbA0w);
    }
}
