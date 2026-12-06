package X;

/* JADX INFO: renamed from: X.LHt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1841LHt extends AbstractC1819LGl {
    public volatile ME5 A00;
    public volatile boolean A01;

    public C1841LHt(1PS r3) {
        super(r3);
        this.A06 = new C5224Mk3(1js.A0e);
        this.A08 = true;
        this.A00 = ME5.A02;
        this.A01 = true;
    }

    @Override // X.AbstractC1819LGl, X.LH3
    public 3DF A0C(C4439MPo c4439MPo) {
        EnumC4248MHx enumC4248MHx;
        csz.A0n(c4439MPo);
        A0W(this.A00.iconVariant);
        4MF r2 = c4439MPo.A04;
        EnumC4090MBk enumC4090MBk = c4439MPo.A02;
        if (enumC4090MBk == null) {
            enumC4090MBk = EnumC4090MBk.LEVEL_3;
        }
        int iA03 = (int) r2.A03((enumC4090MBk == EnumC4090MBk.LEVEL_3 ? EnumC4124MCt.A03 : EnumC4124MCt.A02).themeSize);
        if (iA03 != 24) {
            enumC4248MHx = iA03 != 32 ? EnumC4248MHx.SIZE_20 : EnumC4248MHx.SIZE_16;
        } else {
            enumC4248MHx = EnumC4248MHx.SIZE_12;
        }
        ((AbstractC1819LGl) this).A03 = enumC4248MHx;
        ((AbstractC1819LGl) this).A01 = iA03;
        A0Y(this.A01 ? this.A00.iconColor : 1js.A0f);
        ME5 me5 = this.A00;
        boolean z = this.A01;
        1js r1 = me5.containerColor;
        if (!z) {
            1js r0 = 1js.A08;
            if (r1 != r0) {
                r0 = 1js.A0e;
            }
            r1 = r0;
        }
        A0X(r1);
        1js r3 = this.A00.containerColor;
        1js r4 = 1js.A08;
        if (r3 != r4) {
            r4 = 1js.A0e;
        }
        this.A06 = new C5224Mk3(r4);
        return super.A0C(c4439MPo);
    }
}
