package X;

import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mbu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4803Mbu {
    public C5114MhE A00;
    public String A01;
    public String A02;
    public String A03;
    public List A04;

    public C4803Mbu() {
        QJa qJa = QJa.A00;
        C5114MhE c5114MhE = new C5114MhE(null, true);
        this.A04 = qJa;
        this.A00 = c5114MhE;
        this.A01 = null;
        this.A02 = null;
        this.A03 = null;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4803Mbu) {
                C4803Mbu c4803Mbu = (C4803Mbu) obj;
                if (!csz.areEqual(this.A04, c4803Mbu.A04) || !csz.areEqual(this.A00, c4803Mbu.A00) || !csz.areEqual(this.A01, c4803Mbu.A01) || !csz.areEqual(this.A02, c4803Mbu.A02) || !csz.areEqual(this.A03, c4803Mbu.A03) || !csz.A11()) {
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
        StringBuilder sbA0t = 001.A0t(list, "WriteWithAIGenerateSuggestionsResponse(result=");
        sbA0t.append(", errorInfo=");
        sbA0t.append(c5114MhE);
        AbstractC1604L6x.A1B(str, str2, sbA0t);
        AbstractC1604L6x.A1T(sbA0t, str3);
        return 4HX.A0l(", everstoreId=", (String) null, sbA0t);
    }
}
