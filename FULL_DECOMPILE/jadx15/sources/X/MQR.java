package X;

import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MQR {
    public static volatile iNC A06;
    public static volatile iMu A07;
    public static volatile C4769MbM A08;
    public static volatile ImmutableList A09;
    public MQM A00;
    public iMv A01;
    public C4769MbM A02;
    public MMb A03;
    public MQN A04;
    public Set A05;

    private iMu A01() {
        if (this.A05.contains("navBarTransparency")) {
            return null;
        }
        if (A07 == null) {
            synchronized (this) {
                if (A07 == null) {
                    A07 = new iMu();
                }
            }
        }
        return A07;
    }

    public iNC A00() {
        if (this.A05.contains("navBarTheme")) {
            return null;
        }
        if (A06 == null) {
            synchronized (this) {
                if (A06 == null) {
                    HashSet hashSetA13 = 001.A13();
                    iNC inc = new iNC();
                    inc.A00 = Collections.unmodifiableSet(hashSetA13);
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    A06 = inc;
                }
            }
        }
        return A06;
    }

    public C4769MbM A02() {
        if (this.A05.contains("searchScopeConfig")) {
            return this.A02;
        }
        if (A08 == null) {
            synchronized (this) {
                if (A08 == null) {
                    HashSet hashSetA13 = 001.A13();
                    A08 = new C4769MbM(0Rv.A00, 4HX.A0o("searchState", hashSetA13, hashSetA13));
                }
            }
        }
        return A08;
    }

    public ImmutableList A03() {
        if (this.A05.contains("iconActionButtonConfigs")) {
            return null;
        }
        if (A09 == null) {
            synchronized (this) {
                if (A09 == null) {
                    A09 = ImmutableList.of();
                }
            }
        }
        return A09;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MQR) {
                MQR mqr = (MQR) obj;
                if (!csz.areEqual(this.A00, mqr.A00) || !csz.areEqual(this.A01, mqr.A01) || !csz.areEqual(A03(), mqr.A03()) || !csz.areEqual(A00(), mqr.A00()) || !csz.areEqual(A01(), mqr.A01()) || !csz.areEqual(A02(), mqr.A02()) || !csz.areEqual(this.A03, mqr.A03) || !csz.areEqual(this.A04, mqr.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((2nh.A04(this.A04, 2nh.A04(this.A03, 2nh.A04(A02(), 2nh.A04(A01(), 2nh.A04(A00(), AbstractC1604L6x.A03(2nh.A04(A03(), 2nh.A04(this.A01, ((AbstractC1604L6x.A03(2nh.A04(this.A00, 40545) * 31, 1237) + 1237) * 31) + 1237)) * 31, 1237) + 1237)) * 31 * 31) * 31 * 31)) * 31) + 1237) * 31) + 1237;
    }
}
