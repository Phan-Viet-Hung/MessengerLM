package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mi3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5164Mi3 {
    public float A00;
    public 7HS A01;
    public MJD A02;
    public C4802Mbt A03;
    public Integer A04;
    public String A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;

    public /* synthetic */ C5164Mi3(float f, int i, boolean z, boolean z2) {
        f = (i & 1) != 0 ? 100.0f : f;
        M9I m9i = M9I.A00;
        Integer num = 0Rv.A00;
        7HS r5 = 7HS.A11;
        boolean zA1P = Dhg.A1P(i & 64, z);
        boolean zA0n = 002.A0n(i & 128);
        boolean z3 = (i & 256) != 0;
        boolean z4 = (i & 512) == 0 ? z2 : false;
        MGY mgy = MGY.A3J;
        C4802Mbt c4802Mbt = new C4802Mbt();
        c4802Mbt.A04 = true;
        c4802Mbt.A01 = mgy;
        c4802Mbt.A02 = mgy;
        c4802Mbt.A00 = mgy;
        c4802Mbt.A03 = true;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = f;
        this.A02 = m9i;
        this.A0A = true;
        this.A04 = num;
        this.A01 = r5;
        this.A05 = null;
        this.A07 = zA1P;
        this.A06 = zA0n;
        this.A09 = z3;
        this.A08 = z4;
        this.A03 = c4802Mbt;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5164Mi3) {
                C5164Mi3 c5164Mi3 = (C5164Mi3) obj;
                if (Float.compare(this.A00, c5164Mi3.A00) != 0 || !csz.areEqual(this.A02, c5164Mi3.A02) || this.A0A != c5164Mi3.A0A || this.A04 != c5164Mi3.A04 || this.A01 != c5164Mi3.A01 || !csz.areEqual(this.A05, c5164Mi3.A05) || this.A07 != c5164Mi3.A07 || this.A06 != c5164Mi3.A06 || this.A09 != c5164Mi3.A09 || this.A08 != c5164Mi3.A08 || !csz.areEqual(this.A03, c5164Mi3.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A03, 2n6.A03(this.A08, 2n6.A03(this.A09, 2n6.A03(this.A06, 2n6.A03(this.A07, (002.A05(this.A01, (2n6.A03(this.A0A, 002.A05(this.A02, Dhg.A01(this.A00))) + AbstractC4959MeT.A00(this.A04)) * 31) + 18o.A03(this.A05)) * 31)))));
    }

    public String toString() {
        float f = this.A00;
        MJD mjd = this.A02;
        boolean z = this.A0A;
        Integer num = this.A04;
        7HS r8 = this.A01;
        String str = this.A05;
        boolean z2 = this.A07;
        boolean z3 = this.A06;
        boolean z4 = this.A09;
        boolean z5 = this.A08;
        C4802Mbt c4802Mbt = this.A03;
        StringBuilder sbA0v = 001.A0v("MetaAIUIConfig(bottomSheetInitialHeightPercent=");
        sbA0v.append(f);
        sbA0v.append(", headerAlignment=");
        sbA0v.append(mjd);
        sbA0v.append(", shouldShowMetaAiDonut=");
        sbA0v.append(z);
        sbA0v.append(", buttonType=");
        sbA0v.append(AbstractC4959MeT.A01(num));
        sbA0v.append(", buttonIconName=");
        sbA0v.append(r8);
        sbA0v.append(", headerTitle=");
        sbA0v.append(str);
        sbA0v.append(", isEdit=");
        sbA0v.append(z2);
        sbA0v.append(", isActionButtonVisible=");
        sbA0v.append(z3);
        sbA0v.append(", isNavigationButtonVisible=");
        sbA0v.append(z4);
        sbA0v.append(", isFullBottomSheet=");
        sbA0v.append(z5);
        return 18n.A0U(c4802Mbt, ", contentUIConfig=", sbA0v);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C5164Mi3() {
        boolean z = false;
        this(0.0f, 2047, z, z);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
