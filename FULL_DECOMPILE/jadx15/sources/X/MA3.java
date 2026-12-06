package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MA3 extends MJL {
    public 5MI A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MA3) {
                MA3 ma3 = (MA3) obj;
                if (!csz.areEqual(this.A02, ma3.A02) || !csz.areEqual(this.A01, ma3.A01) || this.A00 != ma3.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A06(this.A01, 18k.A0A(this.A02)) + 002.A04(this.A00);
    }

    public String toString() {
        String str = this.A02;
        String str2 = this.A01;
        5MI r2 = this.A00;
        StringBuilder sbA0w = 001.A0w("OnTextPromptSelected(promptText=", str);
        sbA0w.append(", promptId=");
        sbA0w.append(str2);
        return 18n.A0U(r2, ", promptAction=", sbA0w);
    }
}
