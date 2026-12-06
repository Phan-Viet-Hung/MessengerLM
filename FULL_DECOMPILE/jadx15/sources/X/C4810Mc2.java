package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mc2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4810Mc2 {
    public float A00;
    public float A01;
    public int A02;
    public long A03;
    public Yod A04;
    public boolean A05;

    public static final C4810Mc2 A00(Yod yod, float f, float f2, int i, long j, boolean z) {
        csz.A0f(yod);
        C4810Mc2 c4810Mc2 = new C4810Mc2();
        c4810Mc2.A01 = f;
        c4810Mc2.A00 = f2;
        c4810Mc2.A04 = yod;
        c4810Mc2.A02 = i;
        c4810Mc2.A03 = j;
        c4810Mc2.A05 = z;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c4810Mc2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4810Mc2) {
                C4810Mc2 c4810Mc2 = (C4810Mc2) obj;
                if (Float.compare(this.A01, c4810Mc2.A01) != 0 || Float.compare(this.A00, c4810Mc2.A00) != 0 || !csz.areEqual(this.A04, c4810Mc2.A04) || this.A02 != c4810Mc2.A02 || this.A03 != c4810Mc2.A03 || this.A05 != c4810Mc2.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A05, Dhl.A03(this.A03, (002.A05(this.A04, 18o.A01(Dhg.A01(this.A01), this.A00)) + this.A02) * 31));
    }

    public String toString() {
        float f = this.A01;
        float f2 = this.A00;
        Yod yod = this.A04;
        int i = this.A02;
        long j = this.A03;
        boolean z = this.A05;
        StringBuilder sbA0v = 001.A0v("UiState(trimmerPlayheadPositionPercent=");
        sbA0v.append(f);
        sbA0v.append(", numFramesInMaxTrimSelection=");
        sbA0v.append(f2);
        sbA0v.append(", filmstripFrames=");
        sbA0v.append(yod);
        sbA0v.append(", selectedTrimDurationSecs=");
        sbA0v.append(i);
        sbA0v.append(", videoSeekPositionMs=");
        sbA0v.append(j);
        return 7Bt.A0w(", isInteractionDisabled=", sbA0v, z);
    }
}
