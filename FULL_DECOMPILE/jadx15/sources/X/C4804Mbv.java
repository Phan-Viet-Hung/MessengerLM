package X;

import java.util.List;

/* JADX INFO: renamed from: X.Mbv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4804Mbv {
    public final C5114MhE A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final List A04;

    public C4804Mbv(C5114MhE c5114MhE, String str, String str2, String str3, List list) {
        this.A04 = list;
        this.A00 = c5114MhE;
        this.A01 = str;
        this.A02 = str2;
        this.A03 = str3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4804Mbv) {
                C4804Mbv c4804Mbv = (C4804Mbv) obj;
                if (!this.A04.equals(c4804Mbv.A04) || !this.A00.equals(c4804Mbv.A00) || !csz.areEqual(this.A01, c4804Mbv.A01) || !csz.areEqual(this.A02, c4804Mbv.A02) || !csz.areEqual(this.A03, c4804Mbv.A03) || !csz.A11()) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((002.A05(this.A00, 18k.A07(this.A04)) + 18o.A03(this.A01)) * 31) + 18o.A03(this.A02)) * 31) + 18o.A03(this.A03)) * 31;
    }

    public String toString() {
        List list = this.A04;
        C5114MhE c5114MhE = this.A00;
        String str = this.A01;
        String str2 = this.A02;
        String str3 = this.A03;
        StringBuilder sbA0t = 001.A0t(list, "WriteWithAISuggestionStreamResponse(result=");
        sbA0t.append(", errorInfo=");
        sbA0t.append(c5114MhE);
        AbstractC1604L6x.A1B(str, str2, sbA0t);
        AbstractC1604L6x.A1T(sbA0t, str3);
        return 4HX.A0l(", everstoreId=", (String) null, sbA0t);
    }
}
