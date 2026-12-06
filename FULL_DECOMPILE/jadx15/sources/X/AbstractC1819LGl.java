package X;

/* JADX INFO: renamed from: X.LGl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC1819LGl extends LH3 {
    public float A00;
    public int A01;
    public C5077MgZ A02;
    public EnumC4248MHx A03;
    public 1js A04;
    public C5224Mk3 A05;
    public C5224Mk3 A06;
    public C5224Mk3 A07;
    public boolean A08;
    public EnumC4250MHz A09;

    @Override // X.LH3
    public 3DF A0C(C4439MPo c4439MPo) {
        C5224Mk3 c5224Mk3;
        csz.A0n(c4439MPo);
        C5224Mk3 c5224Mk4 = this.A07;
        if (c5224Mk4 == null) {
            throw 001.A0Q("Required value was null.");
        }
        1js r4 = this.A04;
        float f = this.A00;
        if (f <= 0.0f) {
            r4 = null;
        }
        float f2 = this.A01;
        if (r4 != null) {
            f2 += f * 2.0f;
        }
        1js r2 = this.A08 ? c5224Mk4.A02 : 1js.A0f;
        C1843LHw c1843LHwA0F = AbstractC5347Mmr.A0F(super.A02);
        C5077MgZ c5077MgZ = this.A02;
        if (c5077MgZ == null) {
            throw 001.A0Q("Required value was null.");
        }
        csz.A0n(c5077MgZ);
        ((AbstractC1828LGu) c1843LHwA0F).A01 = c5077MgZ;
        EnumC4250MHz enumC4250MHz = this.A09;
        if (enumC4250MHz == null) {
            throw 001.A0Q("Required value was null.");
        }
        c1843LHwA0F.A0Z(enumC4250MHz);
        EnumC4248MHx enumC4248MHx = this.A03;
        if (enumC4248MHx == null) {
            throw 001.A0Q("Required value was null.");
        }
        c1843LHwA0F.A0Y(enumC4248MHx);
        if (r2 != null) {
            c1843LHwA0F.A0a(r2);
        } else {
            ((AbstractC1828LGu) c1843LHwA0F).A00 = c4439MPo.A01(c5224Mk4);
        }
        c1843LHwA0F.A06 = false;
        c1843LHwA0F.A0S("FDSContainedIcon");
        c1843LHwA0F.A0H(f2);
        c1843LHwA0F.A0G(f2);
        3DF r3 = c1843LHwA0F.ASx(c4439MPo);
        if (r3 == null) {
            return null;
        }
        9A6 r5 = 9A6.A00();
        r5.setShape(1);
        if (this.A08) {
            c5224Mk3 = this.A05;
            if (c5224Mk3 == null) {
                throw 001.A0Q("Required value was null.");
            }
        } else {
            c5224Mk3 = this.A06;
        }
        r5.setColor(c4439MPo.A01(c5224Mk3));
        if (r4 != null) {
            r5.setStroke(super.A03.A03(this.A00), c4439MPo.A00(r4));
        }
        r3.A1D(r5);
        return r3;
    }

    public final void A0V(ady adyVar) {
        csz.A0n(adyVar);
        C5077MgZ c5077MgZA0A = A0A(adyVar);
        if (c5077MgZA0A == null) {
            ((AbstractC5347Mmr) this).A00 = true;
            c5077MgZA0A = null;
        }
        this.A02 = c5077MgZA0A;
    }

    public final void A0W(EnumC4250MHz enumC4250MHz) {
        csz.A0n(enumC4250MHz);
        this.A09 = enumC4250MHz;
    }

    public final void A0X(1js r2) {
        csz.A0n(r2);
        this.A05 = new C5224Mk3(r2);
    }

    public final void A0Y(1js r2) {
        csz.A0n(r2);
        this.A07 = new C5224Mk3(r2);
    }
}
