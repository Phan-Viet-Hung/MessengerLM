package X;

/* JADX INFO: renamed from: X.Mhx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5158Mhx {
    public final String A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final boolean A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;

    public C5158Mhx(String str, String str2, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.A01 = str;
        this.A02 = str2;
        this.A03 = str3;
        this.A00 = str4;
        this.A04 = z;
        this.A05 = z2;
        this.A06 = z3;
        this.A09 = z4;
        this.A08 = z5;
        this.A07 = z6;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5158Mhx) {
                C5158Mhx c5158Mhx = (C5158Mhx) obj;
                if (!csz.areEqual(this.A01, c5158Mhx.A01) || !csz.areEqual(this.A02, c5158Mhx.A02) || !csz.areEqual(this.A03, c5158Mhx.A03) || !csz.areEqual(this.A00, c5158Mhx.A00) || this.A04 != c5158Mhx.A04 || this.A05 != c5158Mhx.A05 || this.A06 != c5158Mhx.A06 || this.A09 != c5158Mhx.A09 || this.A08 != c5158Mhx.A08 || this.A07 != c5158Mhx.A07) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A07, 2n6.A03(this.A08, 2n6.A03(this.A09, 2n6.A03(this.A06, 2n6.A03(this.A05, 2n6.A03(this.A04, ((((((18o.A03(this.A01) * 31) + 18o.A03(this.A02)) * 31) + 18o.A03(this.A03)) * 31) + 4HW.A07(this.A00)) * 31))))));
    }

    public String toString() {
        String str = this.A01;
        String str2 = this.A02;
        String str3 = this.A03;
        String str4 = this.A00;
        boolean z = this.A04;
        boolean z2 = this.A05;
        boolean z3 = this.A06;
        boolean z4 = this.A09;
        boolean z5 = this.A08;
        boolean z6 = this.A07;
        StringBuilder sbA0w = 001.A0w("ThreadPreviewData(backgroundImageUrl=", str);
        sbA0w.append(", foregroundImageUrl=");
        sbA0w.append(str2);
        sbA0w.append(", videoIntroUrl=");
        sbA0w.append(str3);
        sbA0w.append(", audioIntroUrl=");
        sbA0w.append(str4);
        sbA0w.append(", canPlayIntroMedia=");
        sbA0w.append(z);
        sbA0w.append(", isPaused=");
        sbA0w.append(z2);
        sbA0w.append(", shouldFadeInIntroVideo=");
        sbA0w.append(z3);
        sbA0w.append(", shouldPlayAudioAndVideo=");
        sbA0w.append(z4);
        sbA0w.append(", shouldMuteVideoRegardlessOfSystemVolume=");
        sbA0w.append(z5);
        return 7Bt.A0w(", shouldLoopVideo=", sbA0w, z6);
    }

    public C5158Mhx() {
        this(null, null, null, null, false, false, true, false, false, false);
    }
}
