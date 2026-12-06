package X;

/* JADX INFO: renamed from: X.M5g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3941M5g extends AbstractC4346MLr {
    public final C4792Mbj A00;
    public final String A01;
    public final boolean A02;
    public final boolean A03;

    public C3941M5g(C4792Mbj c4792Mbj, String str, boolean z, boolean z2) {
        this.A00 = c4792Mbj;
        this.A01 = str;
        this.A03 = z;
        this.A02 = z2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C3941M5g) {
                C3941M5g c3941M5g = (C3941M5g) obj;
                if (!csz.areEqual(this.A00, c3941M5g.A00) || !csz.areEqual(this.A01, c3941M5g.A01) || this.A03 != c3941M5g.A03 || this.A02 != c3941M5g.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A02, 2n6.A03(this.A03, ((002.A04(this.A00) * 31) + 4HW.A07(this.A01)) * 31));
    }

    public String toString() {
        C4792Mbj c4792Mbj = this.A00;
        String str = this.A01;
        boolean z = this.A03;
        boolean z2 = this.A02;
        StringBuilder sbA0t = 001.A0t(c4792Mbj, "ResultScreen(generatedImageResponse=");
        sbA0t.append(", displayPromptOverride=");
        sbA0t.append(str);
        sbA0t.append(", actionButtonEnabled=");
        sbA0t.append(z);
        return 7Bt.A0w(", enableResultImageFadeIn=", sbA0t, z2);
    }
}
