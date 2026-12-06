package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.McM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4830McM {
    public boolean A08 = false;
    public boolean A06 = false;
    public int A02 = 50;
    public int A01 = 100;
    public boolean A09 = false;
    public int A03 = 3;
    public int A04 = 50;
    public boolean A07 = false;
    public int A05 = Integer.MAX_VALUE;
    public int A00 = 0;

    public C4830McM() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4830McM) {
                C4830McM c4830McM = (C4830McM) obj;
                if (this.A08 != c4830McM.A08 || this.A06 != c4830McM.A06 || this.A02 != c4830McM.A02 || this.A01 != c4830McM.A01 || this.A09 != c4830McM.A09 || this.A03 != c4830McM.A03 || this.A04 != c4830McM.A04 || this.A07 != c4830McM.A07 || this.A05 != c4830McM.A05 || this.A00 != c4830McM.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = (((2n6.A03(this.A07, (((2n6.A03(this.A09, (((((2n6.A03(this.A06, 4HW.A0A(this.A08)) + this.A02) * 31) + this.A01) * 31) + ((int) (0 >>> 32))) * 31) + this.A03) * 31) + this.A04) * 31) + this.A05) * 31) + this.A00) * 31;
        int iA00 = 2n6.A00();
        return ((AbstractC1604L6x.A03(iA03, iA00) + iA00) * 31) + iA00;
    }

    public String toString() {
        boolean z = this.A08;
        boolean z2 = this.A06;
        int i = this.A02;
        int i2 = this.A01;
        boolean z3 = this.A09;
        int i3 = this.A03;
        int i4 = this.A04;
        boolean z4 = this.A07;
        int i5 = this.A05;
        int i6 = this.A00;
        StringBuilder sbA0u = 18l.A0u("StreamingTextConfig(useTextStreamingV2=", z);
        sbA0u.append(", enableImprovedScrollLogic=");
        sbA0u.append(z2);
        sbA0u.append(", streamingAnimationDelayPerToken=");
        sbA0u.append(i);
        sbA0u.append(", streamingAnimationDelayPerChunk=");
        sbA0u.append(i2);
        sbA0u.append(", streamingAnimationMinDelayPerToken=");
        sbA0u.append(0L);
        sbA0u.append(", usesChunkAdjustedStreamingSpeed=");
        sbA0u.append(z3);
        sbA0u.append(", streamingAnimationLinePeekCount=");
        sbA0u.append(i3);
        sbA0u.append(", streamingAnimationScrollByDurationMsPeek=");
        sbA0u.append(i4);
        sbA0u.append(", useSpannableTextAsDep=");
        sbA0u.append(z4);
        sbA0u.append(", streamingCatchUpTokenThreshold=");
        sbA0u.append(i5);
        sbA0u.append(", fadeEffectZoneSize=");
        sbA0u.append(i6);
        sbA0u.append(", isFadeEffectEnabled=");
        sbA0u.append(false);
        sbA0u.append(", revealFromStart=");
        sbA0u.append(false);
        sbA0u.append(", useDrawTimeReveal=");
        sbA0u.append(false);
        return 7Bt.A0w(", useAsyncWordReveal=", sbA0u, false);
    }
}
