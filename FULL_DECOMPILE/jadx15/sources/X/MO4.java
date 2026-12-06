package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MO4 {
    public CharSequence A00;
    public boolean A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MO4) {
                MO4 mo4 = (MO4) obj;
                if (!csz.areEqual(this.A00, mo4.A00) || this.A01 != mo4.A01) {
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
        CharSequence charSequence = this.A00;
        return 7Bt.A0w(", wasTruncated=", 001.A0t(charSequence, "TruncationResult(text="), this.A01);
    }
}
