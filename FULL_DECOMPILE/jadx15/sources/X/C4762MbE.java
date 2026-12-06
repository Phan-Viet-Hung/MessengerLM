package X;

/* JADX INFO: renamed from: X.MbE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4762MbE {
    public final CharSequence A00;
    public final Integer A01;

    public C4762MbE(CharSequence charSequence, Integer num) {
        this.A00 = charSequence;
        this.A01 = num;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4762MbE) {
                C4762MbE c4762MbE = (C4762MbE) obj;
                if (!this.A00.equals(c4762MbE.A00) || !csz.areEqual(this.A01, c4762MbE.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A07(this.A00) + 002.A04(this.A01);
    }

    public String toString() {
        return 18n.A0U(this.A01, ", scrollWidthPx=", 001.A0t(this.A00, "InlineLatexTextSegment(text="));
    }
}
