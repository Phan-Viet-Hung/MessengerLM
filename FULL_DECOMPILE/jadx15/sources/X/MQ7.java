package X;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MQ7 {
    public int A00;
    public MBQ A01;
    public C4411MOm A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public List A08;
    public List A09;
    public boolean A0A;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MQ7) {
                MQ7 mq7 = (MQ7) obj;
                if (!csz.areEqual(this.A06, mq7.A06) || !csz.areEqual(this.A07, mq7.A07) || this.A00 != mq7.A00 || this.A0A != mq7.A0A || this.A01 != mq7.A01 || !csz.areEqual(this.A02, mq7.A02) || !csz.areEqual(this.A03, mq7.A03) || !csz.areEqual(this.A08, mq7.A08) || !csz.areEqual(this.A09, mq7.A09) || !csz.areEqual(this.A05, mq7.A05) || !csz.areEqual(this.A04, mq7.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((002.A05(this.A09, 002.A05(this.A08, (((((2n6.A03(this.A0A, (002.A06(this.A07, 18k.A0A(this.A06)) + this.A00) * 31) + 002.A04(this.A01)) * 31) + 002.A04(this.A02)) * 31) + 18o.A03(this.A03)) * 31)) + 18o.A03(this.A05)) * 31) + 4HW.A07(this.A04);
    }

    public String toString() {
        String str = this.A06;
        String str2 = this.A07;
        int i = this.A00;
        boolean z = this.A0A;
        MBQ mbq = this.A01;
        C4411MOm c4411MOm = this.A02;
        String str3 = this.A03;
        List list = this.A08;
        List list2 = this.A09;
        String str4 = this.A05;
        String str5 = this.A04;
        StringBuilder sbA0w = 001.A0w("ArenaSheetOutcome(id=", str);
        AbstractC1604L6x.A1M(sbA0w, str2);
        sbA0w.append(", probabilityBps=");
        sbA0w.append(i);
        sbA0w.append(", isViewerPick=");
        sbA0w.append(z);
        sbA0w.append(", result=");
        sbA0w.append(mbq);
        sbA0w.append(", viewerPick=");
        sbA0w.append(c4411MOm);
        sbA0w.append(", colorHex=");
        sbA0w.append(str3);
        sbA0w.append(ANQ.A00(419));
        sbA0w.append(list);
        sbA0w.append(", pricePoints=");
        sbA0w.append(list2);
        sbA0w.append(", competitorImageUrl=");
        sbA0w.append(str4);
        return 4HX.A0l(", competitorId=", str5, sbA0w);
    }
}
