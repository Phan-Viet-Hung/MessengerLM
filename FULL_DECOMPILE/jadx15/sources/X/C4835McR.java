package X;

import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.McR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4835McR {
    public gnP A00;
    public Boolean A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public List A07;
    public List A08;
    public List A09;
    public boolean A0A;

    public C4835McR() {
        QJa qJa = QJa.A00;
        this.A03 = null;
        this.A04 = null;
        this.A06 = null;
        this.A01 = null;
        this.A02 = null;
        this.A07 = qJa;
        this.A05 = null;
        this.A00 = null;
        this.A09 = qJa;
        this.A08 = qJa;
        this.A0A = true;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4835McR) {
                C4835McR c4835McR = (C4835McR) obj;
                if (!csz.areEqual(this.A03, c4835McR.A03) || !csz.areEqual(this.A04, c4835McR.A04) || !csz.areEqual(this.A06, c4835McR.A06) || !csz.areEqual(this.A01, c4835McR.A01) || !csz.areEqual(this.A02, c4835McR.A02) || !this.A07.equals(c4835McR.A07) || !csz.areEqual(this.A05, c4835McR.A05) || !csz.areEqual(this.A00, c4835McR.A00) || !this.A09.equals(c4835McR.A09) || !this.A08.equals(c4835McR.A08) || this.A0A != c4835McR.A0A) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A0A, 002.A05(this.A08, 002.A05(this.A09, (((002.A05(this.A07, ((((((((18o.A03(this.A03) * 31) + 18o.A03(this.A04)) * 31) + 18o.A03(this.A06)) * 31) + 002.A04(this.A01)) * 31) + 18o.A03(this.A02)) * 31) + 18o.A03(this.A05)) * 31) + 18l.A04(this.A00)) * 31)));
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
        boolean z = this.A0A;
        StringBuilder sbA0w = 001.A0w("UIState(description=", str);
        AbstractC1604L6x.A19(", displayName=", str2, str3, sbA0w);
        sbA0w.append(", isVerified=");
        sbA0w.append(bool);
        AbstractC1605L6y.A0C(list, gnp, str4, str5, sbA0w);
        sbA0w.append(list2);
        sbA0w.append(", recentPosts=");
        sbA0w.append(list3);
        return 7Bt.A0w(", isLoading=", sbA0w, z);
    }
}
