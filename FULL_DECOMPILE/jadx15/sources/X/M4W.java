package X;

import android.os.Handler;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M4W extends AbstractC5149Mho {
    public Handler A00;
    public C4428MPd A01;

    public void A04() {
        String strSubstring = null;
        this.A04 = null;
        int i = super.A00;
        if (i >= 0) {
            List list = this.A07;
            if (i < list.size()) {
                int i2 = super.A00;
                int iA0A = 7Bt.A0A(list, i2);
                int iA0A2 = i2 < 18k.A0C(list) ? 7Bt.A0A(list, i2 + 1) : this.A05.length();
                String str = this.A05;
                if (iA0A >= str.length() || iA0A >= iA0A2) {
                    return;
                }
                String strSubstring2 = str.substring(iA0A, iA0A2);
                int i3 = super.A00;
                int iA0A3 = 7Bt.A0A(list, i3);
                int iA0A4 = i3 < 18k.A0C(list) ? 7Bt.A0A(list, i3 + 1) : this.A05.length();
                String str2 = this.A05;
                if (iA0A3 < str2.length() && iA0A3 < iA0A4) {
                    strSubstring = str2.substring(iA0A3, iA0A4);
                }
                this.A04 = strSubstring;
                C4428MPd c4428MPd = this.A01;
                MXI mxi = this.A02;
                if (mxi != null) {
                    mxi.A00.A02(strSubstring2);
                }
                this.A04 = strSubstring2;
                super.A01 = iA0A2;
                this.A06 = this.A05.substring(iA0A2);
                super.A00++;
                N9Y n9y = new N9Y(this);
                this.A03 = n9y;
                this.A00.postDelayed(n9y, c4428MPd.A04 * ((long) ANR.A10(strSubstring2, " ").size()));
            }
        }
    }
}
