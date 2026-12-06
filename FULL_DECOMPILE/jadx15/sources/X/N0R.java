package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N0R implements NR7 {
    public InterfaceC6707NSb A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N0R) {
                N0R n0r = (N0R) obj;
                if (!csz.areEqual(this.A00, n0r.A00) || !csz.areEqual(this.A01, n0r.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A01, 18k.A07(this.A00));
    }

    public String toString() {
        return 4HX.A0l(", currentEmoji=", this.A01, 001.A0t(this.A00, "EmojiPickerFragmentArgs(foaUserSession="));
    }
}
