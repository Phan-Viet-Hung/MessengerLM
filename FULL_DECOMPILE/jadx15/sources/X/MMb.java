package X;

import android.view.View;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MMb {
    public View.OnClickListener A00;
    public String A01;
    public String A02;
    public boolean A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MMb) {
                MMb mMb = (MMb) obj;
                if (!csz.areEqual(this.A01, mMb.A01) || this.A03 != mMb.A03 || !csz.areEqual(this.A00, mMb.A00) || !csz.A11() || !csz.areEqual(this.A02, mMb.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((2nh.A04(this.A02, 2nh.A04(this.A00, (2nh.A02(2nh.A03(this.A01), this.A03) * 31) + 1237) * 31) * 31) + 1237) * 31) + 1237;
    }
}
