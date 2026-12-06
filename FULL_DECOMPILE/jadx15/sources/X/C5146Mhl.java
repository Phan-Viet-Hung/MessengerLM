package X;

import java.util.List;

/* JADX INFO: renamed from: X.Mhl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5146Mhl {
    public final long A00;
    public final String A01;
    public final String A02;
    public final List A03;
    public final AbstractC4550MUb A04;
    public final C4740Mas A05;
    public final boolean A06;

    public C5146Mhl(String str, String str2, List list, AbstractC4550MUb abstractC4550MUb, C4740Mas c4740Mas, long j, boolean z) {
        this.A04 = abstractC4550MUb;
        this.A02 = str;
        this.A03 = list;
        this.A05 = c4740Mas;
        this.A00 = j;
        this.A01 = str2;
        this.A06 = z;
    }

    public static AbstractC4550MUb A00(C5146Mhl c5146Mhl) {
        csz.A0n(c5146Mhl);
        return c5146Mhl.A04;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5146Mhl) {
                C5146Mhl c5146Mhl = (C5146Mhl) obj;
                if (!this.A04.equals(c5146Mhl.A04) || !this.A02.equals(c5146Mhl.A02) || !csz.areEqual(this.A03, c5146Mhl.A03) || !csz.areEqual(this.A05, c5146Mhl.A05) || this.A00 != c5146Mhl.A00 || !csz.areEqual(this.A01, c5146Mhl.A01) || this.A06 != c5146Mhl.A06) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A06, (Dhl.A03(this.A00, (((002.A06(this.A02, 18k.A07(this.A04)) + 002.A04(this.A03)) * 31) + 002.A04(this.A05)) * 31) + 4HW.A07(this.A01)) * 31);
    }

    public String toString() {
        AbstractC4550MUb abstractC4550MUb = this.A04;
        String str = this.A02;
        List list = this.A03;
        C4740Mas c4740Mas = this.A05;
        long j = this.A00;
        String str2 = this.A01;
        boolean z = this.A06;
        StringBuilder sbA0t = 001.A0t(abstractC4550MUb, "UnifiedResponseSectionDataInput(content=");
        AbstractC1604L6x.A1S(sbA0t, str);
        sbA0t.append(", nestedResponses=");
        sbA0t.append(list);
        sbA0t.append(", embeddedScreensDataModel=");
        sbA0t.append(c4740Mas);
        sbA0t.append(", messageSentTimeMs=");
        sbA0t.append(j);
        sbA0t.append(", header=");
        sbA0t.append(str2);
        return 7Bt.A0w(", isStreaming=", sbA0t, z);
    }
}
