package X;

/* JADX INFO: renamed from: X.MOs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4417MOs {
    public int A00;
    public int A01;
    public long A02;
    public long A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4417MOs) {
                C4417MOs c4417MOs = (C4417MOs) obj;
                if (this.A03 != c4417MOs.A03 || this.A02 != c4417MOs.A02 || this.A01 != c4417MOs.A01 || this.A00 != c4417MOs.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((002.A02(this.A02, 002.A01(this.A03)) + this.A01) * 31) + this.A00;
    }

    public String toString() {
        long j = this.A03;
        long j2 = this.A02;
        int i = this.A01;
        int i2 = this.A00;
        StringBuilder sbA0t = 18l.A0t("BotCaptionTimestamp(startTimestamp=", j);
        sbA0t.append(18j.A00(232));
        sbA0t.append(j2);
        sbA0t.append(QJC.A00(23));
        sbA0t.append(i);
        return AbstractC1604L6x.A0j(", endIndex=", sbA0t, i2);
    }
}
