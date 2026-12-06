package X;

import java.util.List;

/* JADX INFO: renamed from: X.Mi1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5162Mi1 {
    public final gnP A00;
    public final Boolean A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final List A07;
    public final List A08;
    public final List A09;

    public C5162Mi1(gnP gnp, Boolean bool, String str, String str2, String str3, String str4, String str5, List list, List list2, List list3) {
        this.A03 = str;
        this.A04 = str2;
        this.A06 = str3;
        this.A01 = bool;
        this.A02 = str4;
        this.A07 = list;
        this.A05 = str5;
        this.A00 = gnp;
        this.A09 = list2;
        this.A08 = list3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5162Mi1) {
                C5162Mi1 c5162Mi1 = (C5162Mi1) obj;
                if (!csz.areEqual(this.A03, c5162Mi1.A03) || !csz.areEqual(this.A04, c5162Mi1.A04) || !csz.areEqual(this.A06, c5162Mi1.A06) || !csz.areEqual(this.A01, c5162Mi1.A01) || !csz.areEqual(this.A02, c5162Mi1.A02) || !this.A07.equals(c5162Mi1.A07) || !csz.areEqual(this.A05, c5162Mi1.A05) || !csz.areEqual(this.A00, c5162Mi1.A00) || !this.A09.equals(c5162Mi1.A09) || !this.A08.equals(c5162Mi1.A08)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A08, 002.A05(this.A09, (((002.A05(this.A07, ((((((((18o.A03(this.A03) * 31) + 18o.A03(this.A04)) * 31) + 18o.A03(this.A06)) * 31) + 002.A04(this.A01)) * 31) + 18o.A03(this.A02)) * 31) + 18o.A03(this.A05)) * 31) + 18l.A04(this.A00)) * 31));
    }

    public String toString() {
        String str = this.A03;
        String str2 = this.A04;
        String str3 = this.A06;
        Boolean bool = this.A01;
        String str4 = this.A02;
        List list = this.A07;
        String str5 = this.A05;
        gnP gnp = this.A00;
        List list2 = this.A09;
        List list3 = this.A08;
        StringBuilder sbA0w = 001.A0w("EntityDetails(description=", str);
        AbstractC1604L6x.A19(", displayName=", str2, str3, sbA0w);
        sbA0w.append(", isVerified=");
        sbA0w.append(bool);
        AbstractC1605L6y.A0C(list, gnp, str4, str5, sbA0w);
        sbA0w.append(list2);
        return 18n.A0U(list3, ", recentPosts=", sbA0w);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C5162Mi1() {
        QJa qJa = QJa.A00;
        this(null, null, null, null, null, null, null, qJa, qJa, qJa);
    }
}
