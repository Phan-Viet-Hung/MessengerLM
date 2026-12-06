package X;

import android.view.View;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KP9 implements InterfaceC0688Ko1 {
    public static volatile HeterogeneousMap A0K;
    public static volatile Boolean A0L;
    public final long A00;
    public final View.OnClickListener A01;
    public final Kn5 A02;
    public final JGK A03;
    public final JVL A04;
    public final JtP A05;
    public final K1d A06;
    public final JVQ A07;
    public final Jtd A08;
    public final JtQ A09;
    public final DYq A0A;
    public final U60 A0B;
    public final CharSequence A0C;
    public final CharSequence A0D;
    public final CharSequence A0E;
    public final boolean A0F;
    public final boolean A0G;
    public final HeterogeneousMap A0H;
    public final Boolean A0I;
    public final Set A0J;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    public KP9(K6E k6e) {
        this.A01 = k6e.A01;
        this.A0C = k6e.A0E;
        this.A04 = k6e.A04;
        this.A00 = k6e.A00;
        this.A0I = k6e.A0D;
        this.A02 = k6e.A02;
        this.A0H = k6e.A0C;
        this.A05 = k6e.A05;
        this.A06 = k6e.A06;
        this.A07 = k6e.A07;
        this.A08 = k6e.A08;
        this.A0F = k6e.A0I;
        this.A0G = k6e.A0J;
        this.A0D = k6e.A0F;
        CharSequence charSequence = k6e.A0G;
        HqA.A1L(charSequence);
        this.A0E = charSequence;
        this.A0B = k6e.A0B;
        this.A09 = k6e.A09;
        JGK jgk = k6e.A03;
        2nh.A06(jgk, "viewType");
        this.A03 = jgk;
        this.A0A = k6e.A0A;
        this.A0J = Collections.unmodifiableSet(k6e.A0H);
        if (this.A00 == 0) {
            throw 001.A0Q("Check failed.");
        }
        if (this.A0E.length() <= 0) {
            throw 001.A0Q("Check failed.");
        }
        int iA1T = 001.A1T(this.A04);
        int i = this.A09 != null ? iA1T + 1 : iA1T;
        int i2 = this.A05 != null ? i + 1 : i;
        int i3 = this.A08 != null ? i2 + 1 : i2;
        if ((this.A07 != null ? i3 + 1 : i3) > 1) {
            throw 001.A0Q("We only support one type of accessory for the view model");
        }
    }

    public HeterogeneousMap A00() {
        if (this.A0J.contains("metadataMap")) {
            return this.A0H;
        }
        if (A0K == null) {
            synchronized (this) {
                if (A0K == null) {
                    A0K = HeterogeneousMap.A02();
                }
            }
        }
        return A0K;
    }

    public boolean A01() {
        Boolean bool;
        if (this.A0J.contains("isEnabled")) {
            bool = this.A0I;
        } else {
            if (A0L == null) {
                synchronized (this) {
                    if (A0L == null) {
                        A0L = 001.A0M();
                    }
                }
            }
            bool = A0L;
        }
        return bool.booleanValue();
    }

    @Override // X.InterfaceC0688Ko1
    public JGK DTa() {
        return this.A03;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof KP9) {
                KP9 kp9 = (KP9) obj;
                if (!csz.areEqual(this.A01, kp9.A01) || !csz.areEqual(this.A0C, kp9.A0C) || !csz.areEqual(this.A04, kp9.A04) || this.A00 != kp9.A00 || A01() != kp9.A01() || !csz.areEqual(this.A02, kp9.A02) || !csz.areEqual(A00(), kp9.A00()) || !csz.areEqual(this.A05, kp9.A05) || !csz.areEqual(this.A06, kp9.A06) || !csz.areEqual(this.A07, kp9.A07) || !csz.areEqual(this.A08, kp9.A08) || this.A0F != kp9.A0F || this.A0G != kp9.A0G || !csz.areEqual(this.A0D, kp9.A0D) || !this.A0E.equals(kp9.A0E) || this.A0B != kp9.A0B || !csz.areEqual(this.A09, kp9.A09) || this.A03 != kp9.A03 || !csz.areEqual(this.A0A, kp9.A0A)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2nh.A04(this.A0A, (2nh.A04(this.A09, (2nh.A04(this.A0E, 2nh.A04(this.A0D, 2nh.A02(2nh.A02(2nh.A04(this.A08, 2nh.A04(this.A07, 2nh.A04(this.A06, 2nh.A04(this.A05, 2nh.A04(A00(), 2nh.A04(this.A02, 2nh.A02(2nh.A01(2nh.A04(this.A04, 2nh.A04(this.A0C, 2nh.A03(this.A01))), this.A00), A01())))) * 31 * 31))), this.A0F), this.A0G))) * 31) + 18o.A02(this.A0B)) * 31) + this.A03.ordinal());
    }
}
