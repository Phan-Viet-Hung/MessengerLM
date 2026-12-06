package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N2P implements NRK {
    public CharSequence A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N2P) {
                N2P n2p = (N2P) obj;
                if (!csz.areEqual(this.A00, n2p.A00) || !csz.areEqual(this.A01, n2p.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (002.A04(this.A00) * 31) + 4HW.A07(this.A01);
    }

    public String toString() {
        return 4HX.A0l(", displayPrompt=", this.A01, 001.A0t(this.A00, "PromptUpdated(prompt="));
    }
}
