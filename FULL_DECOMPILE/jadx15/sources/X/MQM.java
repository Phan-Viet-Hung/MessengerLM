package X;

import android.view.View;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MQM {
    public static volatile Integer A03;
    public static volatile Integer A04;
    public View.OnClickListener A00;
    public Integer A01;
    public Set A02;

    public Integer A00() {
        if (this.A02.contains("backButtonState")) {
            return null;
        }
        if (A03 == null) {
            synchronized (this) {
                if (A03 == null) {
                    A03 = 0Rv.A00;
                }
            }
        }
        return A03;
    }

    public Integer A01() {
        if (this.A02.contains("backButtonStyle")) {
            return this.A01;
        }
        if (A04 == null) {
            synchronized (this) {
                if (A04 == null) {
                    A04 = 0Rv.A00;
                }
            }
        }
        return A04;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MQM) {
                MQM mqm = (MQM) obj;
                if (A00() != mqm.A00() || A01() != mqm.A01() || !csz.areEqual(this.A00, mqm.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Integer numA00 = A00();
        int iIntValue = (numA00 == null ? -1 : numA00.intValue()) + 31;
        Integer numA01 = A01();
        return 2nh.A04(this.A00, (iIntValue * 31) + (numA01 != null ? numA01.intValue() : -1)) * 31;
    }
}
