package X;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: X.Mhc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5137Mhc {
    public final float A00;
    public final int A01;
    public final long A02;
    public final long A03;
    public final boolean A04;
    public final boolean A05;

    public /* synthetic */ C5137Mhc(DefaultConstructorMarker defaultConstructorMarker, float f, int i, int i2, long j, long j2, boolean z, boolean z2) {
        19H.A02(98868);
        int iA09 = 18k.A09(18l.A0M(85X.A00()), 72621171068437094L);
        this.A04 = true;
        this.A03 = 200L;
        this.A00 = 0.5f;
        this.A05 = true;
        this.A02 = 100L;
        this.A01 = iA09;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5137Mhc) {
                C5137Mhc c5137Mhc = (C5137Mhc) obj;
                if (Float.compare(0.5f, 0.5f) != 0 || this.A01 != c5137Mhc.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((2n6.A03(true, 18o.A01((4HW.A0A(true) + 200) * 31, 0.5f)) + 100) * 31) + this.A01;
    }

    public String toString() {
        int i = this.A01;
        StringBuilder sbA0u = 18l.A0u("AiHomeAutoplayConfig(isAutoplayEnabled=", true);
        sbA0u.append(", measurementIntervalMs=");
        sbA0u.append(200L);
        sbA0u.append(", minimumVisibilityRatio=");
        sbA0u.append(0.5f);
        sbA0u.append(", muteVideos=");
        sbA0u.append(true);
        sbA0u.append(", autoplayStartDelayMs=");
        sbA0u.append(100L);
        return AbstractC1604L6x.A0j(", maxAutoplayCount=", sbA0u, i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public C5137Mhc() {
        long j = 0;
        float f = 0.0f;
        this(null, f, 0, 63, j, j, 0 == true ? 1 : 0, 0 == true ? 1 : 0);
    }
}
