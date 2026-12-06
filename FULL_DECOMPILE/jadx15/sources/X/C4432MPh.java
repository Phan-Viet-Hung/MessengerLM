package X;

/* JADX INFO: renamed from: X.MPh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4432MPh {
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4432MPh) {
                C4432MPh c4432MPh = (C4432MPh) obj;
                if (!csz.areEqual(this.A02, c4432MPh.A02) || !csz.areEqual(this.A05, c4432MPh.A05) || !csz.areEqual(this.A00, c4432MPh.A00) || !csz.areEqual(this.A03, c4432MPh.A03) || !csz.areEqual(this.A04, c4432MPh.A04) || !csz.areEqual(this.A01, c4432MPh.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((002.A06(this.A03, 002.A06(this.A00, 002.A06(this.A05, 18k.A0A(this.A02)))) + 18o.A03(this.A04)) * 31) + 4HW.A07(this.A01);
    }

    public String toString() {
        String str = this.A02;
        String str2 = this.A05;
        String str3 = this.A00;
        String str4 = this.A03;
        String str5 = this.A04;
        String str6 = this.A01;
        StringBuilder sbA0w = 001.A0w("AccountLinkingApp(imageUrl=", str);
        AbstractC1604L6x.A1M(sbA0w, str2);
        sbA0w.append(", ctaLabel=");
        sbA0w.append(str3);
        sbA0w.append(", integrationFbid=");
        sbA0w.append(str4);
        sbA0w.append(", integrationSlug=");
        sbA0w.append(str5);
        return 4HX.A0l(", followUpPrompt=", str6, sbA0w);
    }
}
