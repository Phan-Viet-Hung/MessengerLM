package X;

/* JADX INFO: renamed from: X.MbL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4768MbL {
    public final String A00;
    public final String A01;

    public C4768MbL(String str, String str2) {
        csz.A0n(str);
        this.A01 = str;
        this.A00 = str2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4768MbL) {
                C4768MbL c4768MbL = (C4768MbL) obj;
                if (!this.A01.equals(c4768MbL.A01) || !csz.areEqual(this.A00, c4768MbL.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(false, (18k.A0A(this.A01) + 18o.A03(this.A00)) * 31);
    }

    public String toString() {
        return 0SF.A1I("WriteSuggestion(text=", this.A01, ", suggestionId=", this.A00, ", isPrefetched=", ")", false);
    }
}
