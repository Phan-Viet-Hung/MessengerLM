package X;

/* JADX INFO: renamed from: X.MPf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4430MPf {
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public boolean A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4430MPf) {
                C4430MPf c4430MPf = (C4430MPf) obj;
                if (!csz.areEqual(this.A02, c4430MPf.A02) || !csz.areEqual(this.A00, c4430MPf.A00) || !csz.areEqual(this.A01, c4430MPf.A01) || !csz.areEqual(this.A03, c4430MPf.A03) || this.A05 != c4430MPf.A05 || !csz.areEqual(this.A04, c4430MPf.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A03(this.A05, 002.A06(this.A03, 002.A06(this.A01, 002.A06(this.A00, 18k.A0A(this.A02))))) + 18o.A03(this.A04);
    }

    public String toString() {
        String str = this.A02;
        String str2 = this.A00;
        String str3 = this.A01;
        String str4 = this.A03;
        boolean z = this.A05;
        String str5 = this.A04;
        StringBuilder sbA0w = 001.A0w("ImaginePresetsIntentsPreset(id=", str);
        sbA0w.append(", displayText=");
        sbA0w.append(str2);
        AbstractC1604L6x.A14(", fullPrompt=", str3, str4, sbA0w);
        sbA0w.append(", requiresImageSelection=");
        sbA0w.append(z);
        return 4HX.A0l(", mediaPickerSubtitle=", str5, sbA0w);
    }
}
