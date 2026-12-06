package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N2Y implements NRK {
    public final CharSequence A00;
    public final String A01;

    public N2Y(String str, CharSequence charSequence) {
        csz.A0n(charSequence);
        this.A00 = charSequence;
        this.A01 = str;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N2Y) {
                N2Y n2y = (N2Y) obj;
                if (!this.A00.equals(n2y.A00) || !csz.areEqual(this.A01, n2y.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A07(this.A00) + 18o.A03(this.A01);
    }

    public String toString() {
        return 4HX.A0l(", displayPrompt=", this.A01, 001.A0t(this.A00, "PromptSubmitted(prompt="));
    }
}
