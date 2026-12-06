package X;

/* JADX INFO: renamed from: X.MPy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4448MPy {
    public C4785Mbc A00;
    public C4785Mbc A01;
    public MOV A02;
    public MOV A03;
    public Integer A04;
    public Integer A05;
    public Integer A06;
    public Integer A07;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4448MPy) {
                C4448MPy c4448MPy = (C4448MPy) obj;
                if (!csz.areEqual(this.A01, c4448MPy.A01) || !csz.areEqual(this.A00, c4448MPy.A00) || !csz.areEqual(this.A05, c4448MPy.A05) || !csz.areEqual(this.A04, c4448MPy.A04) || !csz.areEqual(this.A03, c4448MPy.A03) || !csz.areEqual(this.A02, c4448MPy.A02) || this.A06 != c4448MPy.A06 || !csz.areEqual(this.A07, c4448MPy.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA05 = (((((((002.A05(this.A00, 18k.A07(this.A01)) + 002.A04(this.A05)) * 31) + 002.A04(this.A04)) * 31) + 002.A04(this.A03)) * 31) + 002.A04(this.A02)) * 31;
        Integer num = this.A06;
        return ((iA05 + (num == null ? 0 : 4HX.A06(num, AbstractC4540MTr.A00(num)))) * 31) + 18l.A04(this.A07);
    }

    public String toString() {
        C4785Mbc c4785Mbc = this.A01;
        C4785Mbc c4785Mbc2 = this.A00;
        Integer num = this.A05;
        Integer num2 = this.A04;
        MOV mov = this.A03;
        MOV mov2 = this.A02;
        Integer num3 = this.A06;
        Integer num4 = this.A07;
        StringBuilder sbA0t = 001.A0t(c4785Mbc, "AmericanFootballGameContent(homeTeam=");
        sbA0t.append(", awayTeam=");
        sbA0t.append(c4785Mbc2);
        sbA0t.append(", homeScore=");
        sbA0t.append(num);
        sbA0t.append(", awayScore=");
        sbA0t.append(num2);
        sbA0t.append(", homeRecord=");
        sbA0t.append(mov);
        sbA0t.append(", awayRecord=");
        sbA0t.append(mov2);
        sbA0t.append(", seasonType=");
        sbA0t.append(num3 != null ? AbstractC4540MTr.A00(num3) : "null");
        return 18n.A0U(num4, ", week=", sbA0t);
    }
}
