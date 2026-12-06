package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MPN {
    public Integer A00;
    public String A01;
    public String A02;
    public NEU A03;
    public boolean A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MPN) {
                MPN mpn = (MPN) obj;
                if (!csz.areEqual(this.A03, mpn.A03) || this.A04 != mpn.A04 || this.A00 != mpn.A00 || !csz.areEqual(this.A01, mpn.A01) || !csz.areEqual(this.A02, mpn.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = 2n6.A03(this.A04, 18k.A07(this.A03));
        Integer num = this.A00;
        return 4HW.A08(this.A02, (AbstractC1603L6w.A05(num, MT7.A00(num), iA03) + 18o.A03(this.A01)) * 31);
    }

    public String toString() {
        NEU neu = this.A03;
        boolean z = this.A04;
        Integer num = this.A00;
        String str = this.A01;
        String str2 = this.A02;
        StringBuilder sbA0t = 001.A0t(neu, "EmbeddedScreensState(embeddedScreensData=");
        sbA0t.append(", isStreaming=");
        sbA0t.append(z);
        sbA0t.append(7Bq.A00(651));
        sbA0t.append(num != null ? MT7.A00(num) : "null");
        sbA0t.append(", progressTitle=");
        sbA0t.append(str);
        return 4HX.A0l(", sessionId=", str2, sbA0t);
    }
}
