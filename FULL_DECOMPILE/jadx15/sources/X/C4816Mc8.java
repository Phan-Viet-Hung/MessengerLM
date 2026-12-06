package X;

import java.util.Date;

/* JADX INFO: renamed from: X.Mc8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4816Mc8 {
    public final long A00;
    public final MDQ A01;
    public final MB7 A02;
    public final String A03;
    public final String A04;
    public final Date A05;

    public C4816Mc8(MDQ mdq, MB7 mb7, String str, String str2, Date date, long j) {
        this.A03 = str;
        this.A04 = str2;
        this.A05 = date;
        this.A01 = mdq;
        this.A00 = j;
        this.A02 = mb7;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4816Mc8) {
                C4816Mc8 c4816Mc8 = (C4816Mc8) obj;
                if (!this.A04.equals(c4816Mc8.A04) || !this.A05.equals(c4816Mc8.A05) || this.A01 != c4816Mc8.A01 || this.A00 != c4816Mc8.A00 || this.A02 != c4816Mc8.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A02, Dhl.A03(this.A00, 002.A05(this.A01, 002.A05(this.A05, 002.A06(this.A04, 18k.A0A(this.A03))))));
    }

    public String toString() {
        String str = this.A03;
        String str2 = this.A04;
        Date date = this.A05;
        MDQ mdq = this.A01;
        long j = this.A00;
        MB7 mb7 = this.A02;
        StringBuilder sbA0w = 001.A0w("Task(id=", str);
        AbstractC1604L6x.A1N(sbA0w, str2);
        sbA0w.append(", date=");
        sbA0w.append(date);
        sbA0w.append(", cadence=");
        sbA0w.append(mdq);
        sbA0w.append(", deliveryTimestamp=");
        sbA0w.append(j);
        return 18n.A0U(mb7, ", notification=", sbA0w);
    }
}
