package X;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MPW {
    public int A00;
    public int A01;
    public Integer A02;
    public String A03;
    public List A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MPW) {
                MPW mpw = (MPW) obj;
                if (!csz.areEqual(this.A03, mpw.A03) || this.A02 != mpw.A02 || this.A01 != mpw.A01 || this.A00 != mpw.A00 || !csz.areEqual(this.A04, mpw.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA0A = 18k.A0A(this.A03);
        Integer num = this.A02;
        return 18k.A08(this.A04, (((AbstractC1603L6w.A05(num, AbstractC4541MTs.A00(num), iA0A) + this.A01) * 31) + this.A00) * 31);
    }

    public String toString() {
        String str = this.A03;
        Integer num = this.A02;
        int i = this.A01;
        int i2 = this.A00;
        List list = this.A04;
        StringBuilder sbA0w = 001.A0w("SoccerGameRefresh(gameId=", str);
        sbA0w.append(", status=");
        sbA0w.append(num != null ? AbstractC4541MTs.A00(num) : "null");
        sbA0w.append(", homeScore=");
        sbA0w.append(i);
        sbA0w.append(", awayScore=");
        sbA0w.append(i2);
        return 18n.A0U(list, ", goals=", sbA0w);
    }
}
