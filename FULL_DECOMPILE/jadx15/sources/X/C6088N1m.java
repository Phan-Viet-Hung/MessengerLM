package X;

/* JADX INFO: renamed from: X.N1m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6088N1m implements NRG {
    public int A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C6088N1m) {
                C6088N1m c6088N1m = (C6088N1m) obj;
                if (this.A00 != c6088N1m.A00 || !csz.areEqual(this.A01, c6088N1m.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A01, this.A00 * 31);
    }

    public String toString() {
        return 0SF.A0I(this.A00, "ErrorMaxBottomSheetItemsSelected(maxCount=", ", category=", this.A01, ")");
    }
}
