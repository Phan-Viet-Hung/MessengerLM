package X;

/* JADX INFO: renamed from: X.Mhp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5150Mhp {
    public final String A00;
    public final String A01;
    public final boolean A02;
    public final boolean A03;
    public final boolean A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;

    public C5150Mhp(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.A03 = z;
        this.A01 = str;
        this.A00 = str2;
        this.A04 = z2;
        this.A07 = z3;
        this.A02 = z4;
        this.A05 = z5;
        this.A06 = z6;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5150Mhp) {
                C5150Mhp c5150Mhp = (C5150Mhp) obj;
                if (this.A03 != c5150Mhp.A03 || !csz.areEqual(this.A01, c5150Mhp.A01) || !csz.areEqual(this.A00, c5150Mhp.A00) || this.A04 != c5150Mhp.A04 || this.A07 != c5150Mhp.A07 || this.A02 != c5150Mhp.A02 || this.A05 != c5150Mhp.A05 || this.A06 != c5150Mhp.A06) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A06, 2n6.A03(this.A05, 2n6.A03(this.A02, 2n6.A03(this.A07, 2n6.A03(this.A04, (((4HW.A0A(this.A03) + 18o.A03(this.A01)) * 31) + 4HW.A07(this.A00)) * 31)))));
    }

    public String toString() {
        boolean z = this.A03;
        String str = this.A01;
        String str2 = this.A00;
        boolean z2 = this.A04;
        boolean z3 = this.A07;
        boolean z4 = this.A02;
        boolean z5 = this.A05;
        boolean z6 = this.A06;
        StringBuilder sbA0u = 18l.A0u("ImagineFooterUiState(isDisabled=", z);
        AbstractC1604L6x.A1N(sbA0u, str);
        sbA0u.append(", displayPrompt=");
        sbA0u.append(str2);
        sbA0u.append(", isTypedText=");
        sbA0u.append(z2);
        sbA0u.append(", useTextInputForDisabledPrompt=");
        sbA0u.append(z3);
        sbA0u.append(", alwaysShowAddOn=");
        sbA0u.append(z4);
        sbA0u.append(", shouldAutoFocusTextInput=");
        sbA0u.append(z5);
        return 7Bt.A0w(", shouldClearTextOnFocus=", sbA0u, z6);
    }

    public C5150Mhp() {
        this(null, null, false, false, false, false, true, false);
    }
}
