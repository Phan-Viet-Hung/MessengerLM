package X;

/* JADX INFO: renamed from: X.M5e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3939M5e extends AbstractC4346MLr {
    public final NRY A00;
    public final boolean A01;

    public C3939M5e(NRY nry, boolean z) {
        csz.A0n(nry);
        this.A00 = nry;
        this.A01 = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C3939M5e) {
                C3939M5e c3939M5e = (C3939M5e) obj;
                if (!csz.areEqual(this.A00, c3939M5e.A00) || this.A01 != c3939M5e.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A01, 18k.A07(this.A00));
    }

    public String toString() {
        NRY nry = this.A00;
        return 7Bt.A0w(", isUpsellBannerVisible=", 001.A0t(nry, "SuggestionScreen(imagineSuggestionResponse="), this.A01);
    }
}
