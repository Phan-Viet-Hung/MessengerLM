package X;

/* JADX INFO: renamed from: X.MOc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4401MOc {
    public MPV A00;
    public C4445MPu A01;
    public C4402MOd A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4401MOc) {
                C4401MOc c4401MOc = (C4401MOc) obj;
                if (!csz.areEqual(this.A00, c4401MOc.A00) || !csz.areEqual(this.A01, c4401MOc.A01) || !csz.areEqual(this.A02, c4401MOc.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((18k.A07(this.A00) + 002.A04(this.A01)) * 31) + 18l.A04(this.A02);
    }

    public String toString() {
        MPV mpv = this.A00;
        C4445MPu c4445MPu = this.A01;
        C4402MOd c4402MOd = this.A02;
        StringBuilder sbA0t = 001.A0t(mpv, "BenefitQuotaCommsInfo(metadata=");
        sbA0t.append(", uiConfig=");
        sbA0t.append(c4445MPu);
        return 18n.A0U(c4402MOd, ", welcomeToast=", sbA0t);
    }
}
