package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MaC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4701MaC {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public Integer A08;
    public boolean A09;
    public boolean A0A;
    public final Integer A0B;
    public 1js A05 = 1js.A2N;
    public MDE A07 = MDE.MEDIUM;
    public 5eT A06 = C5237MkH.A0C;

    public C4701MaC(Integer num) {
        this.A0B = num;
    }

    public final C5237MkH A00() {
        Integer num = this.A0B;
        float f = this.A02;
        float f2 = this.A03;
        float f3 = this.A04;
        float f4 = this.A01;
        float f5 = this.A00;
        1js r6 = this.A05;
        Integer num2 = this.A08;
        MDE mde = this.A07;
        5eT r3 = this.A06;
        boolean z = this.A09;
        boolean z2 = this.A0A;
        C5237MkH c5237MkH = new C5237MkH();
        c5237MkH.A09 = num;
        c5237MkH.A02 = f;
        c5237MkH.A03 = f2;
        c5237MkH.A04 = f3;
        c5237MkH.A01 = f4;
        c5237MkH.A00 = f5;
        c5237MkH.A05 = r6;
        c5237MkH.A08 = num2;
        c5237MkH.A07 = mde;
        c5237MkH.A06 = r3;
        c5237MkH.A0A = z;
        c5237MkH.A0B = z2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5237MkH;
    }
}
