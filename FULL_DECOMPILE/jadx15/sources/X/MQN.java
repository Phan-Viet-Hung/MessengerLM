package X;

import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MQN {
    public static volatile Integer A04;
    public static volatile Integer A05;
    public String A00;
    public String A01;
    public String A02;
    public Set A03;

    private Integer A01() {
        Integer num;
        if (this.A03.contains("standardNavBarTextViewGravity")) {
            num = null;
        } else {
            if (A05 == null) {
                synchronized (this) {
                    if (A05 == null) {
                        A05 = 0Rv.A00;
                    }
                }
            }
            num = A05;
        }
        csz.A0p(num);
        return num;
    }

    public Integer A00() {
        Integer num;
        if (this.A03.contains("imageOption")) {
            num = null;
        } else {
            if (A04 == null) {
                synchronized (this) {
                    if (A04 == null) {
                        A04 = 0Rv.A00;
                    }
                }
            }
            num = A04;
        }
        csz.A0p(num);
        return num;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MQN) {
                MQN mqn = (MQN) obj;
                if (!csz.A11() || A00() != mqn.A00() || !csz.areEqual(this.A00, mqn.A00) || !csz.areEqual(this.A01, mqn.A01) || A01() != mqn.A01() || !csz.areEqual(this.A02, mqn.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = 2nh.A03((Object) null) * 31;
        int iA04 = 2nh.A04(this.A01, 2nh.A04(this.A00, ((iA03 * 31) + A00().intValue()) * 31)) * 31 * 31;
        return 2nh.A04(this.A02, ((iA04 * 31) + A01().intValue()) * 31) * 31 * 31;
    }
}
