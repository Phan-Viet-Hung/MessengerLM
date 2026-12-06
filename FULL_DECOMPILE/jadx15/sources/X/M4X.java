package X;

import android.os.Handler;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M4X extends AbstractC5149Mho {
    public Handler A00;
    public C4428MPd A01;

    @Override // X.AbstractC5149Mho
    public void A02() {
        super.A02();
        this.A07.add(18l.A0X());
    }

    public void A04() {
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
                String strSubstring = str.substring(iA0A, iA0A2);
                MXI mxi = this.A02;
                if (mxi != null) {
                    mxi.A00.A02(strSubstring);
                }
                this.A04 = strSubstring;
                N9X n9x = new N9X(this);
                this.A03 = n9x;
                this.A00.postDelayed(n9x, this.A01.A04 * ((long) ANR.A10(strSubstring, " ").size()));
            }
        }
    }
}
