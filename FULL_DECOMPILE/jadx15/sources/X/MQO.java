package X;

import android.view.View;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MQO {
    public static volatile 1js A06;
    public static volatile Integer A07;
    public View.OnClickListener A00;
    public C4285MJi A01;
    public 7OI A02;
    public String A03;
    public String A04;
    public Set A05;

    public 1js A00() {
        1js r0;
        if (this.A05.contains("badgeColor")) {
            r0 = null;
        } else {
            if (A06 == null) {
                synchronized (this) {
                    if (A06 == null) {
                        A06 = 1js.A0a;
                    }
                }
            }
            r0 = A06;
        }
        csz.A0p(r0);
        return r0;
    }

    public Integer A01() {
        Integer num;
        if (this.A05.contains("badgeStyle")) {
            num = null;
        } else {
            if (A07 == null) {
                synchronized (this) {
                    if (A07 == null) {
                        A07 = 0Rv.A01;
                    }
                }
            }
            num = A07;
        }
        csz.A0p(num);
        return num;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MQO) {
                MQO mqo = (MQO) obj;
                if (!csz.areEqual(this.A03, mqo.A03) || A00() != mqo.A00() || A01() != mqo.A01() || !csz.areEqual(this.A04, mqo.A04) || !csz.areEqual(this.A01, mqo.A01) || this.A02 != mqo.A02 || !csz.areEqual(this.A00, mqo.A00) || !csz.A11()) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = AbstractC1604L6x.A03(2nh.A04(this.A01, 2nh.A04(this.A04, (((2nh.A03(this.A03) * 31) + A00().ordinal()) * 31 * 31) + A01().intValue())) * 31, 1237) + 1237;
        7OI r0 = this.A02;
        return 2nh.A04(this.A00, (iA03 * 31) + (r0 != null ? r0.ordinal() : -1)) * 31 * 31 * 31 * 31 * 31 * 31 * 31 * 31 * 31;
    }
}
