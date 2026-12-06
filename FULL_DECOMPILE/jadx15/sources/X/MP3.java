package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MP3 {
    public C4785Mbc A00;
    public C4785Mbc A01;
    public Integer A02;
    public Integer A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MP3) {
                MP3 mp3 = (MP3) obj;
                if (!csz.areEqual(this.A01, mp3.A01) || !csz.areEqual(this.A00, mp3.A00) || !csz.areEqual(this.A03, mp3.A03) || !csz.areEqual(this.A02, mp3.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((002.A05(this.A00, 18k.A07(this.A01)) + 002.A04(this.A03)) * 31) + 18l.A04(this.A02);
    }

    public String toString() {
        C4785Mbc c4785Mbc = this.A01;
        C4785Mbc c4785Mbc2 = this.A00;
        Integer num = this.A03;
        Integer num2 = this.A02;
        StringBuilder sbA0t = 001.A0t(c4785Mbc, "SoccerGameContent(homeTeam=");
        sbA0t.append(", awayTeam=");
        sbA0t.append(c4785Mbc2);
        sbA0t.append(", homeScore=");
        sbA0t.append(num);
        return 18n.A0U(num2, ", awayScore=", sbA0t);
    }
}
