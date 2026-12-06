package X;

import java.util.List;

/* JADX INFO: renamed from: X.Mhi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5143Mhi {
    public final C4376MNd A00;
    public final String A01;
    public final String A02;
    public final List A03;
    public final List A04;
    public final List A05;

    public C5143Mhi(C4376MNd c4376MNd, String str, String str2, List list, List list2, List list3) {
        this.A00 = c4376MNd;
        this.A04 = list;
        this.A03 = list2;
        this.A05 = list3;
        this.A01 = str;
        this.A02 = str2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5143Mhi) {
                C5143Mhi c5143Mhi = (C5143Mhi) obj;
                if (!csz.areEqual(this.A00, c5143Mhi.A00) || !csz.areEqual(this.A04, c5143Mhi.A04) || !csz.areEqual(this.A03, c5143Mhi.A03) || !csz.areEqual(this.A05, c5143Mhi.A05) || !csz.areEqual(this.A01, c5143Mhi.A01) || !csz.areEqual(this.A02, c5143Mhi.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((((002.A04(this.A00) * 31) + 002.A04(this.A04)) * 31) + 002.A04(this.A03)) * 31) + 002.A04(this.A05)) * 31) + 18o.A03(this.A01)) * 31) + 4HW.A07(this.A02);
    }

    public String toString() {
        C4376MNd c4376MNd = this.A00;
        List list = this.A04;
        List list2 = this.A03;
        List list3 = this.A05;
        String str = this.A01;
        String str2 = this.A02;
        StringBuilder sbA0t = 001.A0t(c4376MNd, "MetaAIChatSections(summarize=");
        sbA0t.append(", suggestedActions=");
        sbA0t.append(list);
        sbA0t.append(", madeForThisChat=");
        sbA0t.append(list2);
        sbA0t.append(", whatToSay=");
        sbA0t.append(list3);
        sbA0t.append(", metagenRequestId=");
        sbA0t.append(str);
        return 4HX.A0l(", metagenResponseId=", str2, sbA0t);
    }

    public C5143Mhi() {
        this(null, null, null, null, null, null);
    }
}
